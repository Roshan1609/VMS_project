package com.vms.dto;

import com.vms.enums.PackageName;
import com.vms.enums.PolicyStatus;
import com.vms.enums.ReviewStatus;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record PolicRespDto(
        String customerName,
        @NotNull(message = "Package Name cannot be null")
        PackageName packageName,
        @NotNull
        PolicyStatus policyStatus,
        @NotNull
        double premiumAmount,
        @NotNull
        @NotBlank
        String reviewRemarks,
        @NotNull
        ReviewStatus reviewStatus
) {
}
