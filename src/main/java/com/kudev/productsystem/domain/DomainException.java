package com.kudev.productsystem.domain;

public class DomainException extends RuntimeException {
    public DomainException(String message) {
        super(message);
    }
}