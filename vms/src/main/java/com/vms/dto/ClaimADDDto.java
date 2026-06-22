package com.vms.dto;

import com.vms.enums.ClaimStatus;

public record ClaimADDDto(
        int proposalId,
        String claim_desc,
        Double amount
) {
}
