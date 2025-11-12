package com.benchmark.springdatarest.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Objects;

/**
 * Represents a catalog item with SKU, pricing, and category association.
 * Optimized for Spring Data REST and performance benchmarking.
 */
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
    @Column(name = "id")
    private Long id;

    @Column(name = "sku", nullable = false, unique = true, length = 64)
    @NotBlank(message = "SKU must not be blank")
    @Size(max = 64, message = "SKU cannot exceed 64 characters")
    @Pattern(regexp = "^[A-Z0-9-]+$", message = "SKU must be uppercase alphanumeric with hyphens")
    private String sku;

    @Column(name = "name", nullable = false, length = 128)
    @NotBlank(message = "Name is required")
    @Size(max = 128, message = "Name cannot exceed 128 characters")
    private String name;

    @Column(name = "price", nullable = false, precision = 10, scale = 2)
    @NotNull(message = "Price is mandatory")
    @DecimalMin(value = "0.01", message = "Price must be greater than zero")
    @Digits(integer = 8, fraction = 2, message = "Price format invalid")
    private BigDecimal price;

    @Column(name = "stock", nullable = false)
    @Min(value = 0, message = "Stock cannot be negative")
    private Integer stock = 0;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(
            name = "category_id",
            nullable = false,
            foreignKey = @ForeignKey(name = "fk_item_category")
    )
    @NotNull(message = "Category is required")
    private Category category;

    @Column(name = "updated_at", nullable = false)
    private LocalDateTime updatedAt;

    // ===================================================================
    // Constructors
    // ===================================================================

    /** Default constructor for JPA */
    public Item() {
        this.updatedAt = LocalDateTime.now();
    }

    /** Convenience constructor for test/data setup */
    public Item(String sku, String name, BigDecimal price, Integer stock, Category category) {
        this();
        this.sku = Objects.requireNonNull(sku, "SKU cannot be null");
        this.name = Objects.requireNonNull(name, "Name cannot be null");
        this.price = Objects.requireNonNull(price, "Price cannot be null");
        this.stock = stock != null ? stock : 0;
        this.category = Objects.requireNonNull(category, "Category cannot be null");
    }

    // ===================================================================
    // JPA Lifecycle
    // ===================================================================

    @PrePersist
    protected void onPersist() {
        this.updatedAt = LocalDateTime.now();
    }

    @PreUpdate
    protected void onModify() {
        this.updatedAt = LocalDateTime.now();
    }

    // ===================================================================
    // Business Helpers
    // ===================================================================

    public void increaseStock(int amount) {
        if (amount > 0) {
            this.stock += amount;
        }
    }

    public void decreaseStock(int amount) {
        if (amount > 0 && this.stock >= amount) {
            this.stock -= amount;
        }
    }

    public boolean isInStock() {
        return stock != null && stock > 0;
    }

    // ===================================================================
    // Getters & Setters
    // ===================================================================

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

    // ===================================================================
    // Standard Methods
    // ===================================================================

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

    @Override
    public String toString() {
        return "Item{id=" + id + ", sku='" + sku + "', name='" + name + "'}";
    }
}