package com.vms.dto;

import com.vms.enums.PackageName;
import com.vms.enums.PolicyStatus;

import java.util.List;

public record AdminAddDto(
        List<PackageName> packageName,
        List<PolicyStatus> policyStatus
) {
}
