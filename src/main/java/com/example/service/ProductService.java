package com.example.service;

import com.example.dto.ProductDTO;
import com.example.exception.ProductNotFoundException;
import com.example.model.Product;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicLong;

@Service
public class ProductService {

    private final List<Product> products = new ArrayList<>();
    private final AtomicLong idGenerator = new AtomicLong(0);

    public ProductService() {
        seedProducts();
    }

    private void seedProducts() {
        save(new ProductDTO("Laptop", 1200.00));
        save(new ProductDTO("Phone", 800.00));
        save(new ProductDTO("Headphones", 150.00));
        save(new ProductDTO("Keyboard", 75.00));
        save(new ProductDTO("Monitor", 450.00));
    }

    public List<Product> getAllProducts() {
        return List.copyOf(products);
    }

    public List<Product> getProductsAbovePrice(double price) {
        return products.stream()
                .filter(p -> p.getPrice() > price)
                .toList();
    }

    public List<String> getAllProductNames() {
        return products.stream()
                .map(Product::getName)
                .toList();
    }

    public Optional<Product> findById(Long id) {
        return products.stream()
                .filter(p -> p.getId().equals(id))
                .findFirst();
    }

    public Product getProductById(Long id) {
        return findById(id).orElseThrow(() -> new ProductNotFoundException(id));
    }

    public Product save(ProductDTO dto) {
        Product product = new Product(idGenerator.incrementAndGet(), dto.getName(), dto.getPrice());
        products.add(product);
        return product;
    }
}
