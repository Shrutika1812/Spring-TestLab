package com.shrutika.testing.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;

public record ProductRequest(@NotBlank(message = "Product name is required") String name,
                             @Positive(message = "Price must be greater than zero") double price) {}
