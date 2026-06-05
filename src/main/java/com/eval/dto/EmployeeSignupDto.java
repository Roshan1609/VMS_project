package com.eval.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record EmployeeSignupDto(
        String CompanyName,
        @NotBlank(message = "Username is mandatory")
        @NotNull
        String username,
        @NotBlank(message = "Password is mandatory")
        @NotNull
        String password
) {
}
