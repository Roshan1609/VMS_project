package com.vms.service;

import com.vms.dto.*;
import com.vms.enums.ClaimStatus;
import com.vms.exception.ResourceNotFoundException;
import com.vms.mapper.ClaimMapper;
import com.vms.model.*;
import com.vms.repository.ClaimRepository;
import com.vms.repository.PolicyRepository;
import com.vms.repository.ProposalRepository;
import lombok.AllArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@AllArgsConstructor
public class ClaimService {
    private final PolicyService policyService;
    private final ClaimMapper claimMapper;
    private final PolicyRepository policyRepository;
    private final ClaimRepository claimRepository;
    private final CustomerService customerService;
    private final OfficerService officerService;
    private final ProposalRepository proposalRepository;

    public Claim addClaim(ClaimADDDto dto, String customerUsername) {
        Proposal proposal =
                proposalRepository.findById(dto.proposalId())
                        .orElseThrow(() ->
                                new ResourceNotFoundException("Invalid Proposal"));
        Claim claimlist=ClaimMapper.mapDtoToEntity(dto,proposal);
        claimlist.setClaim_status(ClaimStatus.PENDING);

        return claimRepository.save(claimlist);


    }

    public List<ClaimCustomerDto> getClaims(String username) {

        System.out.println("username"+username);
        List<Claim> list=claimRepository.getClaimByCustomerusername(username);

        return list.stream()
                .map(ClaimMapper::mapEntityToDto)
                .toList();
    }

    public Claim getById(int claimId){
        return claimRepository.findById(claimId)
                .orElseThrow(()->new ResourceNotFoundException("Invalid Claim ID...."));
    }


    public List<ClaimFullDTO> getClaimDetails(int claimId) {
        Claim claim=getById(claimId);
        List<Claim> list=claimRepository.getClaimFullDetailsById(claimId);

        return list.stream()
                .map(ClaimMapper::mapFullEntityToDto)
                .toList();
    }

    public ClaimPendingRespDto getPendingClaims(String username,int page,int size) {
        officerService.getByOfficername(username);
        Pageable pageable=PageRequest.of(page,size);
        Page<Claim> pages=claimRepository.getPendingClaims(pageable);

        List<Claim> list=pages.getContent();
        List<ClaimRespoDto> data=list.stream()
                .map(ClaimMapper::mapDtoStatusToEntity)
                .toList();
        return new ClaimPendingRespDto(
                pages.getTotalPages(),
                pages.getTotalPages(),
                data
        );
    }

    public void updateApproved(int claimId) {
        Claim claim=claimRepository.findById(claimId)
                .orElseThrow(()->new ResourceNotFoundException("Invalid Claim ID...."));
        claim.setClaim_status(ClaimStatus.APPROVED);
        claimRepository.save(claim);
    }

    public void updateRejected(int claimId) {
        Claim claim=claimRepository.findById(claimId)
                .orElseThrow(()->new ResourceNotFoundException("Invalid Claim ID...."));
        claim.setClaim_status(ClaimStatus.REJECTED);
        claimRepository.save(claim);
    }
}
