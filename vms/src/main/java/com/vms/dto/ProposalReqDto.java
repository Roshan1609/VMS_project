package com.vms.dto;

import java.util.List;

public record ProposalReqDto(
        int vehicleId,
        int policyId,
        List<Integer> addonIds
) {
}
