package com.vms.mapper;

import com.vms.dto.ActivePolicyDto;
import com.vms.dto.AdminPolicyDto;
import com.vms.dto.ProposalRespoDto;
import com.vms.model.Proposal;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Component;


public class ProposalMapper {
    private ProposalMapper(){}
    public static ProposalRespoDto mapEntitytoDto(Proposal proposal) {
        return new ProposalRespoDto(
                proposal.getProposalId(),
                proposal.getCustomer().getName(),
                proposal.getVehicle().getModel(),
                proposal.getPolicy().getPackageName(),
                proposal.getStatus()
        );
    }

    public static ActivePolicyDto mapEntityActiveToDto(Proposal proposal) {
        return new ActivePolicyDto(
                proposal.getProposalId(),
                proposal.getCustomer().getName(),
                proposal.getVehicle().getVehicleNumber(),
                proposal.getPolicy().getStartDate(),
                proposal.getPolicy().getPackageName(),
                proposal.getPolicy().getPremiumAmount()
        );
    }

    public static AdminPolicyDto mapEntityAdminToDto(Proposal proposal) {
        return new AdminPolicyDto(
                proposal.getProposalId(),
                proposal.getPolicy().getPackageName(),
                proposal.getPolicy().getPolicyStatus(),
                proposal.getPolicy().getStartDate(),
                proposal.getCustomer().getName(),
                proposal.getPolicy().getOfficer().getName()
        );

    }
}
