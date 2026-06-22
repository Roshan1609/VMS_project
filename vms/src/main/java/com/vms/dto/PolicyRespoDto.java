package com.vms.dto;

import com.vms.model.Policy;

import java.util.List;

public record PolicyRespoDto(
        long Totalpages,
        int size,
        List<AdminPolicyDto> list
) {
}
