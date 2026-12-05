package com.kudev.productsystem.application;

import java.util.UUID;

public class ProductNotFoundException extends RuntimeException {
    public ProductNotFoundException(UUID id) {
        super("No existe el producto con id " + id);
    }
}