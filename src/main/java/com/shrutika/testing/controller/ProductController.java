package com.shrutika.testing.controller;

import com.shrutika.testing.dto.ProductRequest;
import com.shrutika.testing.entity.Product;
import com.shrutika.testing.service.ProductService;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/products")
public class ProductController {
    private final ProductService service;
    public ProductController(ProductService service) { this.service = service; }
    @PostMapping @ResponseStatus(HttpStatus.CREATED)
    public Product create(@Valid @RequestBody ProductRequest request) { return service.create(request); }
    @GetMapping public List<Product> getAll() { return service.getAll(); }
    @GetMapping("/page") public Page<Product> getPage(Pageable pageable) { return service.getPage(pageable); }
    @GetMapping("/{id}") public Product getById(@PathVariable Long id) { return service.getById(id); }
    @PutMapping("/{id}") public Product update(@PathVariable Long id, @Valid @RequestBody ProductRequest request) { return service.update(id, request); }
    @DeleteMapping("/{id}") @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) { service.delete(id); }
}
