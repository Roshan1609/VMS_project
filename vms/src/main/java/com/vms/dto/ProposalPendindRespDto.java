package com.vms.dto;

import java.util.List;

public record ProposalPendindRespDto(
        long totalRecords,
        int totalPages,
        List<ProposalRespoDto> data
) {
}
