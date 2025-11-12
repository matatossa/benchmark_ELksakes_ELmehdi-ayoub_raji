package com.benchmark.jaxrs.service;

import com.benchmark.jaxrs.dto.CategoryDTO;
import com.benchmark.jaxrs.entity.Category;
import com.benchmark.jaxrs.repository.CategoryRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.Optional;

@ApplicationScoped
@Transactional
public class CategoryService {

    @Inject CategoryRepository repo;

    public Page<CategoryDTO> listAll(Pageable p) {
        return repo.findAll(p).map(this::asDto);
    }

    public Optional<CategoryDTO> getOne(Long id) {
        return repo.findById(id).map(this::asDto);
    }

    public CategoryDTO create(CategoryDTO dto) {
        return asDto(repo.save(asEntity(dto)));
    }

    public void remove(Long id) {
        repo.deleteById(id);
    }

    public boolean isPresent(Long id) {
        return repo.existsById(id);
    }

    private CategoryDTO asDto(Category e) {
        return new CategoryDTO(e.getId(), e.getCode(), e.getName());
    }

    private Category asEntity(CategoryDTO d) {
        var c = new Category();
        c.setId(d.getId());
        c.setCode(d.getCode());
        c.setName(d.getName());
        return c;
    }
}