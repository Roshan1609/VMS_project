package com.eval.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.time.Instant;

public record ApplicationResponse(
        @NotNull(message = "Id is mandatory")
        @NotBlank
        int id,
        @NotNull
        @NotBlank
        Instant appliedAt,
        @NotNull(message = "Job Title is mandatory")
        @NotBlank
        String jobTitle,
        @NotNull(message = "Company Name is mandatory")
        @NotBlank
        String companyName
) {
}
