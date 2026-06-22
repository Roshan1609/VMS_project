package com.vms.service;


import com.vms.dto.*;
import com.vms.enums.PackageName;
import com.vms.enums.PolicyStatus;
import com.vms.enums.ProposalStatus;
import com.vms.exception.ResourceNotFoundException;
import com.vms.mapper.PolicyMapper;
import com.vms.mapper.ProposalMapper;
import com.vms.model.Claim;
import com.vms.model.Officer;
import com.vms.model.Policy;
import com.vms.model.Proposal;
import com.vms.repository.ClaimRepository;
import com.vms.repository.OfficerRepository;
import com.vms.repository.PolicyRepository;
import com.vms.repository.ProposalRepository;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;

import java.util.Arrays;
import java.util.List;

@AllArgsConstructor
@Service

public class PolicyService {

    private final ProposalRepository proposalRepository;
    private final ClaimRepository claimRepository;
    private PolicyRepository policyRepository;
    private PolicyMapper policyMapper;
    private OfficerService officerService;
    private final OfficerRepository officerRepository;

    public PolicyReduxRepoDto getAllPolicy(String Officerusername,int page,int size) {

        Pageable pageable=PageRequest.of(page,size);
        Page<Policy> pages=policyRepository.findAll(pageable);
        List<Policy> list=pages.getContent();
        List<PolicRespDto> data=list
                .stream()
                .map(PolicyMapper::mapToPolicyResp)
                .toList();
        return new PolicyReduxRepoDto(
                pages.getTotalElements(),
                pages.getTotalPages(),
                data
        );
    }
    public PolicyRespoDto getAllPageandSize(String username,int page, int size) {
        Pageable pageable=PageRequest.of(page,size);
        Page<Proposal> pages=proposalRepository.getAllActive(true,pageable);
        List<Proposal> list=pages.getContent();
        List<AdminPolicyDto> data=list
                .stream()
                .map(ProposalMapper::mapEntityAdminToDto)
                .toList();
        return new PolicyRespoDto(
                pages.getTotalElements(),
                pages.getTotalPages(),
                data
        );
    }

    public void add(PolicyDto policyDto) {
        Policy policy=policyMapper.mapToPolicy(policyDto);
        policyRepository.save(policy);
    }

    public List<PolicyDto> getByUsername(String username) {
        List<PolicyDto> policy=policyRepository.getByUsername(username);
        return policy;
    }


    public void delete(int id) {
         //validation whether it is correct id or not
        policyRepository.deleteById(id);
    }

    public void update(int id,Policy updatedPolicy) {
        Policy oldpolicy=getById(id);

        oldpolicy.setPackageName(updatedPolicy.getPackageName());
        oldpolicy.setPolicyStatus(updatedPolicy.getPolicyStatus());
        oldpolicy.setPremiumAmount(updatedPolicy.getPremiumAmount());
        oldpolicy.setReviewRemarks(updatedPolicy.getReviewRemarks());
        oldpolicy.setReviewStatus(updatedPolicy.getReviewStatus());

        policyRepository.save(oldpolicy);
    }



    public List<Policy> getType(PolicyStatus policyStatus) {
        return policyRepository.findByPolicyStatus(policyStatus);
    }

    public void addPolicyByOfficerId(int officerId, PolicyDto policyDto) {
        Officer officer=officerService.getByOfficerId(officerId);
        Policy policy=policyMapper.mapToPolicy(policyDto);
        policy.setOfficer(officer);
        policyRepository.save(policy);
    }

    public List<PolicyOfficerDto> getPolicyByOfficerName(String officeuserrname) {
        Officer officer=officerService.getByOfficername(officeuserrname);

        List<Policy> list= policyRepository.findByOfficerUserUsername(officeuserrname);
        return list.stream()
                .map(policyMapper :: mapEntitytoDto)
                .toList();
    }

    public List<PolicyByOfficerIdDto> getPoliciesByOfficer(int officerId) {
        Officer officer=officerService.getByOfficerId(officerId);

        List<PolicyByOfficerIdDto> list=policyRepository.getPolicyByOfficerId(officerId);
        return list;
    }


    public void activate(int proposalId) {
        Proposal proposal=proposalRepository.findById(proposalId)
                .orElseThrow(()->new ResourceNotFoundException("Invalid Proposal ID"));
        proposal.setStatus(ProposalStatus.ACTIVE);
        proposalRepository.save(proposal);
    }

    public CoimbinedStatDto getAllStats(String officerusername) {
        // Total Policies assigned to officer
        List<Policy> policies =
                officerRepository.getAllPolicies();

        // Approved Policies
        List<Proposal> approvedPolicies =
                officerRepository.getApprovedPolicies();

        // Pending Policies
        List<Proposal> pendingPolicies =
                officerRepository.getPendingPolicies();

        // Claims related to officer's policies
        List<Claim> claims =
                claimRepository.getAllClaims();

        List<String> labels=List.of("TotalPolicies","Approved Policy","Pending Policy","Claims");
        List<Long> counts=List.of((long)policies.size(),(long)approvedPolicies.size(),(long)pendingPolicies.size(),(long)claims.size());

        return new CoimbinedStatDto(
                labels,
                counts
        );
    }

    public Policy getById(int id) {
        return policyRepository.findById(id)
                .orElseThrow(()->new ResourceNotFoundException("Invalid Policy ID"));
    }

    public AdminAddDto getTypeStatus(String adminUsername) {
        List<PackageName> name =  Arrays.stream(PackageName.values()).toList();
        List<PolicyStatus> status =  Arrays.stream(PolicyStatus.values()).toList();
        return new AdminAddDto(name,status);
    }

    public List<PolicyPackageDto> getPackage() {
        return policyRepository.findAll()
                .stream()
                .map(p->new PolicyPackageDto(
                        p.getId(),
                        p.getPackageName(),
                        p.getPremiumAmount()
                )).toList();
    }
}
