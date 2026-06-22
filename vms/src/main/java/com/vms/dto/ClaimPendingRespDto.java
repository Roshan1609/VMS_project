package com.vms.dto;

import java.util.List;

public record ClaimPendingRespDto(
        long totalRecords,
        int totalPages,
        List<ClaimRespoDto> data
) {
}
