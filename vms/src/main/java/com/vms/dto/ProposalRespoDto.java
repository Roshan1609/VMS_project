package com.vms.dto;

import com.vms.enums.PackageName;
import com.vms.enums.ProposalStatus;

public record ProposalRespoDto(
        int id,
        String name,
        String Vname,
        PackageName packageName,
        ProposalStatus proposalStatus

) {
}
