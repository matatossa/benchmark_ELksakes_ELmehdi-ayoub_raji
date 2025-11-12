package com.benchmark.jaxrs.service;

import com.benchmark.jaxrs.dto.ItemDTO;
import com.benchmark.jaxrs.entity.Category;
import com.benchmark.jaxrs.entity.Item;
import com.benchmark.jaxrs.repository.CategoryRepository;
import com.benchmark.jaxrs.repository.ItemRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.Optional;

@ApplicationScoped
@Transactional
public class ItemService {

    @Inject ItemRepository itemRepo;
    @Inject CategoryRepository catRepo;

    private volatile boolean joinFetch = false;

    public void enableJoinFetch(boolean flag) {
        this.joinFetch = flag;
    }

    public Page<ItemDTO> list(Pageable p) {
        return itemRepo.findAll(p).map(this::asDto);
    }

    public Optional<ItemDTO> get(Long id) {
        return itemRepo.findById(id).map(this::asDto);
    }

    public Page<ItemDTO> listByCategory(Long catId, Pageable p) {
        var page = joinFetch
                ? itemRepo.findByCategoryIdWithJoin(catId, p)
                : itemRepo.findByCategoryId(catId, p);
        return page.map(this::asDto);
    }

    public ItemDTO create(ItemDTO dto) {
        return asDto(itemRepo.save(asEntity(dto)));
    }

    public void remove(Long id) {
        itemRepo.deleteById(id);
    }

    public boolean exists(Long id) {
        return itemRepo.existsById(id);
    }

    private ItemDTO asDto(Item e) {
        var d = new ItemDTO();
        d.setId(e.getId());
        d.setSku(e.getSku());
        d.setName(e.getName());
        d.setPrice(e.getPrice());
        d.setStock(e.getStock());
        d.setCategoryId(e.getCategory().getId());
        d.setCategoryCode(e.getCategory().getCode());
        d.setCategoryName(e.getCategory().getName());
        return d;
    }

    private Item asEntity(ItemDTO d) {
        var i = new Item();
        i.setId(d.getId());
        i.setSku(d.getSku());
        i.setName(d.getName());
        i.setPrice(d.getPrice());
        i.setStock(d.getStock());

        Category cat = catRepo.findById(d.getCategoryId())
                .orElseThrow(() -> new IllegalArgumentException("Category not found"));
        i.setCategory(cat);
        return i;
    }
}