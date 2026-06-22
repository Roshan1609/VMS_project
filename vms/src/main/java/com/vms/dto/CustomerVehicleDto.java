package com.vms.dto;

import com.vms.enums.VechileType;

public record CustomerVehicleDto(
        int vehicleId,
        String vehicleNumber,
        String model,
        VechileType vehicleType,
        String customerName
) {
}
