package com.vms.dto;

import com.vms.enums.PackageName;
import com.vms.enums.PolicyStatus;

import java.time.Instant;

public record GetAddonByPolicyDto(
        String addon_name,
        String description,
        PackageName packageName,
        PolicyStatus policyStatus,
        String review_remarks
) {

}
