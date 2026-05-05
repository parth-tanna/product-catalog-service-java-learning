package com.example.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;

import java.util.List;

public record ProductWithReviewsRequest(
        @Valid @NotNull(message = "Product is required") ProductDTO product,
        @Valid List<ReviewDTO> reviews
) {
}
