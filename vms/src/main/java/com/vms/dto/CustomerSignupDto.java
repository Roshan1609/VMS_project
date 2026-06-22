package com.vms.dto;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record CustomerSignupDto(

        @NotNull
        @NotBlank
        @Size(min = 4, message = "Name should be at-least 4 characters")
        String name,
        @NotNull
        @NotBlank
        @Size(min = 4, message = "Username should be at-least 4 characters")
        String username,
        @NotNull
        @NotBlank
        @Size(min = 10, message = "Phone number should be at-least 10 characters")
        String phone,
        @NotNull
        @NotBlank
        @Size(min = 10, message = "Address should be at-least 10 characters")
        String address,
        @NotNull(message = "Dob is mandatory")
        @NotBlank
        String dob

) {
}



