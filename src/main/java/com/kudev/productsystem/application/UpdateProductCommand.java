package com.kudev.productsystem.application;

import java.math.BigDecimal;
import java.util.UUID;

public record UpdateProductCommand(UUID id, String name, String description, BigDecimal price) {}