package com.example.service;

import com.example.dto.ProductDTO;
import com.example.exception.ProductNotFoundException;
import com.example.model.Product;
import com.example.model.Review;
import com.example.repository.ProductRepository;
import com.example.repository.ReviewRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
public class ProductService {

    private final ProductRepository repository;
    private final ReviewRepository reviewRepository;

    public ProductService(ProductRepository repository, ReviewRepository reviewRepository) {
        this.repository = repository;
        this.reviewRepository = reviewRepository;
    }

    public Page<Product> getAllProducts(Pageable pageable) {
        return repository.findAll(pageable);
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
        Product product = new Product();
        product.setName(dto.getName());
        product.setPrice(dto.getPrice());
        return repository.save(product);
    }

    @Transactional
    public Product createProductWithReviews(Product product, List<Review> reviews) {
        Product saved = repository.save(product);
        if (reviews == null || reviews.isEmpty()) {
            throw new IllegalArgumentException("At least one review is required");
        }
        for (Review review : reviews) {
            review.setProduct(saved);
            reviewRepository.save(review);
        }
        return saved;
    }
}
