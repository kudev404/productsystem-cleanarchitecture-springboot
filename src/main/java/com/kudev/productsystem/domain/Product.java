package com.kudev.productsystem.domain;

import java.math.BigDecimal;
import java.util.Objects;
import java.util.UUID;

public class Product {

    private final UUID id;
    private String name;
    private String description;
    private BigDecimal price;
    private int stock;
    private boolean active;

    private Product(UUID id, String name, String description,
                    BigDecimal price, int stock, boolean active) {
        this.id = Objects.requireNonNull(id, "id");
        applyDetails(name, description, price);
        if (stock < 0) {
            throw new DomainException("El stock no puede ser negativo.");
        }
        this.stock = stock;
        this.active = active;
    }

    /** Crea un producto nuevo (genera el id y valida las reglas). */
    public static Product create(String name, String description, BigDecimal price, int stock) {
        return new Product(UUID.randomUUID(), name, description, price, stock, true);
    }

    /** Reconstruye un producto existente; lo usará Infrastructure al leer de la BD. */
    public static Product restore(UUID id, String name, String description,
                                  BigDecimal price, int stock, boolean active) {
        return new Product(id, name, description, price, stock, active);
    }

    public void update(String name, String description, BigDecimal price) {
        applyDetails(name, description, price);
    }

    public void increaseStock(int quantity) {
        requirePositive(quantity);
        stock += quantity;
    }

    public void decreaseStock(int quantity) {
        requirePositive(quantity);
        if (!active) {
            throw new DomainException("El producto '" + name + "' no está disponible.");
        }
        if (stock < quantity) {
            throw new DomainException("Stock insuficiente para '" + name + "'.");
        }
        stock -= quantity;
    }

    public void activate() { active = true; }
    public void deactivate() { active = false; }

    public UUID getId() { return id; }
    public String getName() { return name; }
    public String getDescription() { return description; }
    public BigDecimal getPrice() { return price; }
    public int getStock() { return stock; }
    public boolean isActive() { return active; }

    private void applyDetails(String name, String description, BigDecimal price) {
        if (name == null || name.isBlank()) {
            throw new DomainException("El nombre del producto es obligatorio.");
        }
        if (price == null || price.signum() <= 0) {
            throw new DomainException("El precio debe ser mayor a cero.");
        }
        this.name = name.trim();
        this.description = description == null ? null : description.trim();
        this.price = price;
    }

    private static void requirePositive(int quantity) {
        if (quantity <= 0) {
            throw new DomainException("La cantidad debe ser mayor a cero.");
        }
    }

    @Override
    public boolean equals(Object o) {
        return this == o || (o instanceof Product other && id.equals(other.id));
    }

    @Override
    public int hashCode() {
        return id.hashCode();
    }
}