package com.shrutika.testing.service;

import com.shrutika.testing.dto.ProductRequest;
import com.shrutika.testing.entity.Product;
import com.shrutika.testing.exception.ProductNotFoundException;
import com.shrutika.testing.repository.ProductRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class ProductService {
    private final ProductRepository repository;
    public ProductService(ProductRepository repository) { this.repository = repository; }

    @Transactional
    public Product create(ProductRequest request) {
        if (repository.existsByNameIgnoreCase(request.name()))
            throw new IllegalArgumentException("A product with this name already exists");
        return repository.save(new Product(request.name(), request.price()));
    }
    @Transactional(readOnly = true)
    public Product getById(Long id) {
        return repository.findById(id).orElseThrow(() -> new ProductNotFoundException(id));
    }
    @Transactional(readOnly = true)
    public List<Product> getAll() { return repository.findAll(); }
    @Transactional(readOnly = true)
    public Page<Product> getPage(Pageable pageable) { return repository.findAll(pageable); }
    @Transactional
    public Product update(Long id, ProductRequest request) {
        Product product = getById(id);
        product.setName(request.name()); product.setPrice(request.price());
        return repository.save(product);
    }
    @Transactional
    public void delete(Long id) { if (!repository.existsById(id)) throw new ProductNotFoundException(id); repository.deleteById(id); }
}
