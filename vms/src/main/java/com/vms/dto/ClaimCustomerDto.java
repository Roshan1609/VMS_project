package com.vms.dto;

import com.vms.enums.ClaimStatus;

public record ClaimCustomerDto(
        int claimId,
        String claimDescription,
        Double claimAmount,
        ClaimStatus claimStatus,
        String Vname,
        String name
) {
}
