package com.kudev.productsystem.application;

import java.math.BigDecimal;

public record CreateProductCommand(String name, String description, BigDecimal price, int stock) {}