package com.benchmark.springmvc.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(
        name = "category",
        indexes = @Index(name = "idx_category_code", columnList = "code", unique = true)
)
@org.hibernate.annotations.DynamicUpdate
public class Category {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "code", nullable = false, unique = true, length = 32)
    @NotBlank
    @Size(max = 32)
    private String code;

    @Column(name = "name", nullable = false, length = 128)
    @NotBlank
    @Size(max = 128)
    private String name;

    @Column(name = "updated_at", nullable = false)
    private LocalDateTime updatedAt;

    @OneToMany(mappedBy = "category", fetch = FetchType.LAZY, cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Item> items = new ArrayList<>();

    public Category() {
        this.updatedAt = LocalDateTime.now();
    }

    public Category(String code, String name) {
        this();
        this.code = code;
        this.name = name;
    }

    @PrePersist
    void initializeTimestamp() {
        this.updatedAt = LocalDateTime.now();
    }

    @PreUpdate
    void refreshTimestamp() {
        this.updatedAt = LocalDateTime.now();
    }

    public void addItem(Item item) {
        items.add(item);
        item.setCategory(this);
    }

    public void removeItem(Item item) {
        items.remove(item);
        item.setCategory(null);
    }

    // Getters & Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getCode() { return code; }
    public void setCode(String code) { this.code = code; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public LocalDateTime getUpdatedAt() { return updatedAt; }
    public void setUpdatedAt(LocalDateTime updatedAt) { this.updatedAt = updatedAt; }

    public List<Item> getItems() { return items; }
    public void setItems(List<Item> items) { this.items = items != null ? items : new ArrayList<>(); }

    @Override
    public String toString() {
        return "Category{id=" + id + ", code='" + code + "', name='" + name + "'}";
    }
}