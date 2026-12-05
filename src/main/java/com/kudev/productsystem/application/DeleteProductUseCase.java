package com.kudev.productsystem.application;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

@Service
public class DeleteProductUseCase {

    private final ProductRepository products;

    public DeleteProductUseCase(ProductRepository products) {
        this.products = products;
    }

    @Transactional
    public void execute(UUID id) {
        products.findById(id).orElseThrow(() -> new ProductNotFoundException(id));
        products.deleteById(id);
    }
}