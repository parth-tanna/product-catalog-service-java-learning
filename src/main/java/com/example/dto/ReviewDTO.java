package com.example.dto;

import jakarta.validation.constraints.NotBlank;

public record ReviewDTO(
        @NotBlank(message = "Comment is required") String comment
) {
}
