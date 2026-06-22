package com.vms.dto;

import java.util.List;

public record PolicyReduxRepoDto(
        long totalRecords,
        int totalPages,
        List<PolicRespDto> data
) {
}
