package com.example.service;

import com.example.model.Product;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class ProductService {

    private final List<Product> products = new ArrayList<>();

    public ProductService() {
        seedProducts();
    }

    private void seedProducts() {
        products.add(new Product(1L, "Laptop", 1200.00));
        products.add(new Product(2L, "Phone", 800.00));
        products.add(new Product(3L, "Headphones", 150.00));
        products.add(new Product(4L, "Keyboard", 75.00));
        products.add(new Product(5L, "Monitor", 450.00));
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
}
