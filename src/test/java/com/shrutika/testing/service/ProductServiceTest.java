package com.shrutika.testing.service;

import com.shrutika.testing.dto.ProductRequest;
import com.shrutika.testing.entity.Product;
import com.shrutika.testing.exception.ProductNotFoundException;
import com.shrutika.testing.repository.ProductRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ProductServiceTest {
    @Mock ProductRepository repository;
    @InjectMocks ProductService service;

    @Test void createSavesProductWhenNameIsUnique() {
        Product product = new Product("Keyboard", 1200);
        when(repository.existsByNameIgnoreCase("Keyboard")).thenReturn(false);
        when(repository.save(any(Product.class))).thenReturn(product);
        Product result = service.create(new ProductRequest("Keyboard", 1200));
        assertEquals("Keyboard", result.getName());
        verify(repository).save(any(Product.class));
    }
    @Test void createRejectsDuplicateName() {
        when(repository.existsByNameIgnoreCase("Keyboard")).thenReturn(true);
        assertThrows(IllegalArgumentException.class, () -> service.create(new ProductRequest("Keyboard", 1200)));
        verify(repository, never()).save(any());
    }
    @Test void getByIdReturnsProduct() {
        Product product = new Product("Mouse", 500);
        when(repository.findById(1L)).thenReturn(Optional.of(product));
        assertEquals("Mouse", service.getById(1L).getName());
    }
    @Test void getByIdThrowsWhenMissing() {
        when(repository.findById(99L)).thenReturn(Optional.empty());
        assertThrows(ProductNotFoundException.class, () -> service.getById(99L));
    }
}
