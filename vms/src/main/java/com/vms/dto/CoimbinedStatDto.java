package com.vms.dto;

import java.util.List;

public record CoimbinedStatDto(

        List<String> label,
        List<Long> count

) {
}
