package com.vms.dto;

import com.vms.enums.PackageName;
import com.vms.enums.PolicyStatus;

import java.time.Instant;

public record PolicyOfficerDto(
        int id,
        PolicyStatus policyStatus,
        PackageName packageName,
        Instant createdAt,
        int officerId,
        String officerName,
        String userName
) {
}
