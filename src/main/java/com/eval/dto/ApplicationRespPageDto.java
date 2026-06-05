package com.eval.dto;

import java.util.List;

public record ApplicationRespPageDto(
        long totalRecords,
        int totalElements,
        List<ApplicationResponse> data
) {
}
