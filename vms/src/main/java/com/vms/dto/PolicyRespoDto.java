package com.vms.dto;

import java.util.List;

public record PolicyRespoDto(
        long Totalpages,
        int size,
        List<AdminPolicyDto> list
) {
}
