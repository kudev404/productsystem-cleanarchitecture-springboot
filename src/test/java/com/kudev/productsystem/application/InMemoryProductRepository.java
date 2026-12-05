package com.kudev.productsystem.application;

import com.kudev.productsystem.domain.Product;

import java.util.*;

class InMemoryProductRepository implements ProductRepository {

    private final Map<UUID, Product> store = new HashMap<>();

    @Override
    public Product save(Product product) {
        store.put(product.getId(), product);
        return product;
    }

    @Override
    public Optional<Product> findById(UUID id) {
        return Optional.ofNullable(store.get(id));
    }

    @Override
    public List<Product> findAll() {
        return new ArrayList<>(store.values());
    }

    @Override
    public void deleteById(UUID id) {
        store.remove(id);
    }
}