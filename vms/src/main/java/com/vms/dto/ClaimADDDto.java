package com.vms.dto;

public record ClaimADDDto(
        int proposalId,
        String claim_desc,
        Double amount
) {
}
