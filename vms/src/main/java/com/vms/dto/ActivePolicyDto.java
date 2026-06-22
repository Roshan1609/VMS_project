package com.vms.dto;

import com.vms.enums.PackageName;

import java.time.Instant;

public record ActivePolicyDto(
        int proposalId,
        String customerName,
        String vehicleNumber,

        Instant createdAt,
        PackageName policyName,
        Double premiumAmount
) {
}
