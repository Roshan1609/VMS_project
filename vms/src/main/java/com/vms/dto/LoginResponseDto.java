package com.vms.dto;

import com.vms.enums.Role;

public record LoginResponseDto(
        int id,
        String name,
        Role role
) {
}
