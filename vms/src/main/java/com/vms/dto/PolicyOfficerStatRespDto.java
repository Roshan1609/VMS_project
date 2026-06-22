package com.vms.dto;

import java.util.List;

public record PolicyOfficerStatRespDto(
        String title,
        List<String> officername,
        List<Long> numberofPolicy
) {
}
