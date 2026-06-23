package com.vms.dto;

import com.vms.enums.PackageName;
import com.vms.enums.PolicyStatus;

public record GetAddonByPolicyDto(
        String addon_name,
        String description,
        PackageName packageName,
        PolicyStatus policyStatus,
        String review_remarks
) {

}
