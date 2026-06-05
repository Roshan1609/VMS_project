package com.eval.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record JobResponse(
        @NotNull(message = "Id is mandatory")
        @NotBlank
        int id,
        @NotNull(message = "Title is mandatory")
        @NotBlank
        String title,
        @NotNull(message = "Location is mandatory")
        @NotBlank
        String location,
        @NotNull(message = "Salary is mandatory")
        @NotBlank
        Double salary,
        @NotNull(message = "Company Name is mandatory")
        @NotBlank
        String CompanyName
) {
}
