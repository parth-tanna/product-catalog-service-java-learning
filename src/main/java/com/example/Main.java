package com.example;

import com.example.model.Product;
import com.example.service.ProductService;

import java.util.List;
import java.util.Optional;

public class Main {

    public static void main(String[] args) {
        ProductService service = new ProductService();

        System.out.println("All product names:");
        service.getAllProductNames().forEach(name -> System.out.println(" - " + name));

        double threshold = 200.0;
        System.out.println("\nProducts above $" + threshold + ":");
        List<Product> expensive = service.getProductsAbovePrice(threshold);
        expensive.forEach(p -> System.out.println(" - " + p.getName() + " ($" + p.getPrice() + ")"));

        System.out.println("\nLookup product id=99:");
        Optional<Product> maybe = service.findById(99L);
        System.out.println(" - " + maybe.map(Product::getName).orElse("not found"));
    }
}
