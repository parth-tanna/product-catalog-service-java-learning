package com.example.service;

import com.example.dto.ProductDTO;
import com.example.exception.ProductNotFoundException;
import com.example.model.Product;
import com.example.repository.ProductRepository;
import jakarta.annotation.PostConstruct;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ProductService {

    private final ProductRepository repository;

    public ProductService(ProductRepository repository) {
        this.repository = repository;
    }

    @PostConstruct
    void seed() {
        if (repository.count() == 0) {
            save(new ProductDTO("Laptop", 1200.00));
            save(new ProductDTO("Phone", 800.00));
            save(new ProductDTO("Headphones", 150.00));
            save(new ProductDTO("Keyboard", 75.00));
            save(new ProductDTO("Monitor", 450.00));
        }
    }

    public List<Product> getAllProducts() {
        return repository.findAll();
    }

    public List<Product> getProductsAbovePrice(double price) {
        return repository.findAll().stream()
                .filter(p -> p.getPrice() > price)
                .toList();
    }

    public List<String> getAllProductNames() {
        return repository.findAll().stream()
                .map(Product::getName)
                .toList();
    }

    public Optional<Product> findById(Long id) {
        return repository.findById(id);
    }

    public Product getProductById(Long id) {
        return findById(id).orElseThrow(() -> new ProductNotFoundException(id));
    }

    public Product save(ProductDTO dto) {
        Product product = new Product(null, dto.getName(), dto.getPrice());
        return repository.save(product);
    }
}
