package com.vms.dto;

import com.vms.enums.VechileType;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record VechileReqDto(
        @NotBlank
        @NotNull
         String model,
        @NotBlank
        @NotNull
         String vehicleColor,
        @NotBlank
        @NotNull
         String vehicleNumber,

         VechileType vehicleType
) {
}
