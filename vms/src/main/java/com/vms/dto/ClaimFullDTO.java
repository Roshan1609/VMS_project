package com.vms.dto;

import com.vms.enums.ClaimStatus;
import com.vms.enums.PackageName;

public record ClaimFullDTO(
        int claimId,
        String claimDescription,
        Double claimAmount,
        ClaimStatus claimStatus,

        int policyId,
        PackageName packageName,
        Double premiumAmount,

        String customerName,
        String vehicleNumber,
        String officerName
) {
}
