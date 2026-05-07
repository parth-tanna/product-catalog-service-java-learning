package com.example.controller;

import com.example.dto.ProductDTO;
import com.example.dto.ProductWithReviewsRequest;
import com.example.dto.ReviewDTO;
import com.example.model.Product;
import com.example.model.Review;
import com.example.service.ProductService;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/products")
public class ProductController {

    private final ProductService service;

    public ProductController(ProductService service) {
        this.service = service;
    }

    @GetMapping
    public Page<Product> getAllProducts(Pageable pageable) {
        return service.getAllProducts(pageable);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Product> getProductById(@PathVariable("id") Long id) {
        return ResponseEntity.ok(service.getProductById(id));
    }

    @PostMapping
    public ResponseEntity<Product> createProduct(@Valid @RequestBody ProductDTO dto) {
        Product saved = service.save(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(saved);
    }

    @PostMapping("/with-reviews")
    public ResponseEntity<Product> createWithReviews(@Valid @RequestBody ProductWithReviewsRequest request) {
        Product product = new Product();
        product.setName(request.product().getName());
        product.setPrice(request.product().getPrice());

        List<Review> reviews = request.reviews() == null ? List.of() :
                request.reviews().stream().map(this::toReview).toList();

        Product saved = service.createProductWithReviews(product, reviews);
        return ResponseEntity.status(HttpStatus.CREATED).body(saved);
    }

    private Review toReview(ReviewDTO dto) {
        Review review = new Review();
        review.setComment(dto.comment());
        return review;
    }
}
