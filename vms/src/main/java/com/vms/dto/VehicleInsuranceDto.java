package com.vms.dto;

import com.vms.enums.PackageName;
import com.vms.enums.VechileType;

public record VehicleInsuranceDto(
        String model,
        String vehicleColor,
        String vehicleNumber,
        VechileType vechileType,
        PackageName packageName
) {
}
