package com.example.service;

import com.example.dto.ProductDTO;
import com.example.exception.ProductNotFoundException;
import com.example.model.Product;
import com.example.model.Review;
import com.example.repository.ProductRepository;
import com.example.repository.ReviewRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;

import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class ProductServiceTest {

    @Mock
    private ProductRepository repository;

    @Mock
    private ReviewRepository reviewRepository;

    @InjectMocks
    private ProductService service;

    @Test
    void getAllProducts_shouldReturnPageFromRepository() {
        Page<Product> page = new PageImpl<>(List.of(product(1L, "Laptop", 1200.0)));
        when(repository.findAll(PageRequest.of(0, 10))).thenReturn(page);

        Page<Product> result = service.getAllProducts(PageRequest.of(0, 10));

        assertThat(result.getTotalElements()).isEqualTo(1);
        assertThat(result.getContent().get(0).getName()).isEqualTo("Laptop");
        verify(repository, times(1)).findAll(PageRequest.of(0, 10));
    }

    @Test
    void getProductById_shouldReturnProductWhenFound() {
        when(repository.findById(1L)).thenReturn(Optional.of(product(1L, "Phone", 800.0)));

        Product result = service.getProductById(1L);

        assertThat(result.getName()).isEqualTo("Phone");
        verify(repository).findById(1L);
    }

    @Test
    void getProductById_shouldThrowWhenNotFound() {
        when(repository.findById(99L)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> service.getProductById(99L))
                .isInstanceOf(ProductNotFoundException.class)
                .hasMessageContaining("99");
    }

    @Test
    void save_shouldPersistProductFromDto() {
        ProductDTO dto = new ProductDTO("Tablet", 300.0);
        when(repository.save(any(Product.class))).thenReturn(product(10L, "Tablet", 300.0));

        Product result = service.save(dto);

        assertThat(result.getId()).isEqualTo(10L);
        assertThat(result.getName()).isEqualTo("Tablet");
        verify(repository).save(any(Product.class));
    }

    @Test
    void createProductWithReviews_shouldThrowAndNotSaveReviewsWhenListEmpty() {
        Product input = product(null, "Bad", 50.0);
        when(repository.save(input)).thenReturn(product(5L, "Bad", 50.0));

        assertThatThrownBy(() -> service.createProductWithReviews(input, List.of()))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("review");

        verify(reviewRepository, never()).save(any());
    }

    @Test
    void createProductWithReviews_shouldSaveProductAndAllReviews() {
        Product input = product(null, "Headset", 250.0);
        Product saved = product(5L, "Headset", 250.0);
        when(repository.save(input)).thenReturn(saved);

        Review r1 = new Review();
        r1.setComment("Great");
        Review r2 = new Review();
        r2.setComment("Comfortable");

        Product result = service.createProductWithReviews(input, List.of(r1, r2));

        assertThat(result.getId()).isEqualTo(5L);
        assertThat(r1.getProduct()).isEqualTo(saved);
        assertThat(r2.getProduct()).isEqualTo(saved);
        verify(reviewRepository, times(2)).save(any(Review.class));
    }

    private Product product(Long id, String name, double price) {
        Product p = new Product();
        p.setId(id);
        p.setName(name);
        p.setPrice(price);
        return p;
    }
}
