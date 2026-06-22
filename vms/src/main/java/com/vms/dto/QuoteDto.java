package com.vms.dto;

import com.vms.enums.PackageName;

public record QuoteDto(
        PackageName packageName,
        double premiumAmount,
        double addonPrice,
        double totalPremium
) {
}
