package com.vms.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record OfficerSignupDto(
        @NotNull
        @NotBlank
        @Size(min = 4,message = "Name should be more than 4 Character")
        String name,
        @NotNull
        @NotBlank
        @Size(min = 4,message = "Username should be more than 4 Character")
        String username,
        @NotBlank
        @NotNull
        String designation
) {
}
