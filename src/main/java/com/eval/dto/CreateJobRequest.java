package com.eval.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record CreateJobRequest(
        @NotBlank(message = "Title is mandatory")
        String title,
        @NotBlank(message = "Description is mandatory")
        String description,

        String location,
        @NotNull
        Double salary
) {
}
