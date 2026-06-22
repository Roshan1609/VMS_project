package com.vms.dto;

import com.vms.enums.ClaimStatus;
import com.vms.enums.PackageName;
import com.vms.enums.PaymentStatus;
import com.vms.enums.PolicyStatus;

import java.time.Instant;

public record CustomerPolicyDto(
        int id,
        PolicyStatus policyStatus,
        PackageName packageName,
        Double premiumAmount,
        Instant startDate,
        Instant endDate,
        String vehicleNumber,
        PaymentStatus payment_status
) {
}
