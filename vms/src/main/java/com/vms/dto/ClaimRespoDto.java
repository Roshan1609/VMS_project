package com.vms.dto;

import com.vms.enums.ClaimStatus;
import com.vms.enums.PackageName;

public record ClaimRespoDto(
        int id,
        PackageName packageName,
        Double premiumAmount
) {
}
