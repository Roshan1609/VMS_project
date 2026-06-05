package com.eval.dto;

import com.eval.enums.Role;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record SignUpDto (
        @NotBlank(message = "Name is mandatory")
        @NotNull
    String name,
        @NotBlank
        @NotNull
        String resumeSummary,
        @NotBlank(message = "Username is mandatory")
        @NotNull
    String username,
        @NotBlank(message = "Password is mandatory")
     @NotNull
    String password

){

}
