package com.vms.dto;

import com.vms.enums.PackageName;

public record SubmitProposalReqDto(
        int vehicleId,
        PackageName packageName
) {
}
