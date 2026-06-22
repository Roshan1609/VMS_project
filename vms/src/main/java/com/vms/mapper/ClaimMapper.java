package com.vms.mapper;

import com.vms.dto.ClaimADDDto;
import com.vms.dto.ClaimCustomerDto;
import com.vms.dto.ClaimFullDTO;
import com.vms.dto.ClaimRespoDto;
import com.vms.exception.ResourceNotFoundException;
import com.vms.model.Claim;
import com.vms.model.Policy;
import com.vms.model.Proposal;
import com.vms.repository.PolicyRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@AllArgsConstructor

public class ClaimMapper {
    private final PolicyRepository policyRepository;

    public static Claim mapDtoToEntity(ClaimADDDto dto, Proposal proposal) {

        Claim claim=new Claim();
        claim.setProposal(proposal);
        claim.setClaim_desc(dto.claim_desc());
        claim.setAmount(dto.amount());
        return claim;
    }

    public static ClaimCustomerDto mapEntityToDto(Claim claim) {
        return new ClaimCustomerDto(
                claim.getId(),
                claim.getClaim_desc(),
                claim.getAmount(),
                claim.getClaim_status(),
                claim.getProposal().getVehicle().getModel(),
                claim.getProposal().getCustomer().getName()
        );
    }

    public static ClaimFullDTO mapFullEntityToDto(Claim claim) {
        return  new ClaimFullDTO(
                claim.getId(),
                claim.getClaim_desc(),
                claim.getAmount(),
                claim.getClaim_status(),

                claim.getPolicy().getId(),
                claim.getPolicy().getPackageName(),
                claim.getPolicy().getPremiumAmount(),

                claim.getPolicy().getCustomer().getName(),
                claim.getPolicy().getVehicle().getVehicleNumber(),
                claim.getPolicy().getOfficer().getName()


        );
    }

    public static ClaimRespoDto mapDtoStatusToEntity(Claim claim) {
        return new ClaimRespoDto(
                claim.getId(),
                claim.getProposal().getPolicy().getPackageName(),
                claim.getAmount()
        );
    }
}
