package com.eval.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record BookDto(
        @NotNull(message = "Title is mandatory")
        @NotBlank
        String title,
        @NotBlank(message = "Summary is mandatory")
        @NotNull
        String summary
) {
}
