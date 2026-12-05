package com.kudev.productsystem.infrastructure.persistence;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

import java.math.BigDecimal;
import java.util.UUID;

@Entity
@Table(name = "products")
class ProductJpaEntity {

    @Id
    private UUID id;

    @Column(nullable = false, length = 150)
    private String name;

    @Column(length = 1000)
    private String description;

    @Column(nullable = false, precision = 18, scale = 2)
    private BigDecimal price;

    @Column(nullable = false)
    private int stock;

    @Column(nullable = false)
    private boolean active;

    protected ProductJpaEntity() {
        // requerido por JPA
    }

    ProductJpaEntity(UUID id, String name, String description,
                     BigDecimal price, int stock, boolean active) {
        this.id = id;
        this.name = name;
        this.description = description;
        this.price = price;
        this.stock = stock;
        this.active = active;
    }

    UUID getId() { return id; }
    String getName() { return name; }
    String getDescription() { return description; }
    BigDecimal getPrice() { return price; }
    int getStock() { return stock; }
    boolean isActive() { return active; }
}