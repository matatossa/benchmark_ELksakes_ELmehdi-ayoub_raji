package com.benchmark.springmvc.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Objects;

@Entity
@Table(
        name = "item",
        indexes = {
                @Index(name = "idx_item_sku", columnList = "sku", unique = true),
                @Index(name = "idx_item_category", columnList = "category_id")
        }
)
@org.hibernate.annotations.DynamicInsert
@org.hibernate.annotations.DynamicUpdate
public class Item {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "sku", nullable = false, unique = true, length = 64)
    @NotBlank
    @Size(max = 64)
    @Pattern(regexp = "^[A-Z0-9-]+$", message = "Invalid SKU format")
    private String sku;

    @Column(name = "name", nullable = false, length = 128)
    @NotBlank
    @Size(max = 128)
    private String name;

    @Column(name = "price", nullable = false, precision = 10, scale = 2)
    @NotNull
    @DecimalMin(value = "0.01")
    private BigDecimal price;

    @Column(name = "stock", nullable = false)
    @Min(0)
    private Integer stock = 0;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "category_id", nullable = false, foreignKey = @ForeignKey(name = "fk_item_category"))
    @NotNull
    private Category category;

    @Column(name = "updated_at", nullable = false)
    private LocalDateTime updatedAt;

    public Item() {
        this.updatedAt = LocalDateTime.now();
    }

    public Item(String sku, String name, BigDecimal price, Integer stock, Category category) {
        this();
        this.sku = Objects.requireNonNull(sku);
        this.name = Objects.requireNonNull(name);
        this.price = Objects.requireNonNull(price);
        this.stock = stock != null ? stock : 0;
        this.category = Objects.requireNonNull(category);
    }

    @PrePersist
    void onCreate() {
        this.updatedAt = LocalDateTime.now();
    }

    @PreUpdate
    void onUpdate() {
        this.updatedAt = LocalDateTime.now();
    }

    public void adjustStock(int delta) {
        if (delta != 0) {
            this.stock = Math.max(0, this.stock + delta);
        }
    }

    // Getters & Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getSku() { return sku; }
    public void setSku(String sku) { this.sku = sku; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public BigDecimal getPrice() { return price; }
    public void setPrice(BigDecimal price) { this.price = price; }

    public Integer getStock() { return stock; }
    public void setStock(Integer stock) { this.stock = stock != null ? stock : 0; }

    public Category getCategory() { return category; }
    public void setCategory(Category category) { this.category = category; }

    public LocalDateTime getUpdatedAt() { return updatedAt; }
    public void setUpdatedAt(LocalDateTime updatedAt) { this.updatedAt = updatedAt; }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Item item)) return false;
        return Objects.equals(id, item.id) && Objects.equals(sku, item.sku);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, sku);
    }
}