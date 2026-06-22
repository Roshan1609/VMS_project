package com.vms.dto;

import com.vms.enums.PackageName;

public record PolicyPackageDto(
        int id,
        PackageName packageName,
        double premiumAmount
) {
}
