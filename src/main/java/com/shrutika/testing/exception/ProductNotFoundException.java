package com.shrutika.testing.exception;

public class ProductNotFoundException extends RuntimeException {
    public ProductNotFoundException(Long id) { super("Product not found with id: " + id); }
}
