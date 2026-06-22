package com.vms.dto;

import java.util.List;

public record ProposalPageRespDto(
        long totalRecords,
        int totalPages,
        List<ActivePolicyDto> data
) {
}
