package com.vms.service;

import com.vms.dto.*;
import com.vms.enums.PolicyStatus;
import com.vms.enums.ProposalStatus;
import com.vms.enums.ReviewStatus;
import com.vms.exception.ResourceNotFoundException;
import com.vms.mapper.ProposalMapper;
import com.vms.model.*;
import com.vms.repository.*;
import lombok.AllArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@AllArgsConstructor
public class ProposalService {

    private final ProposalRepository proposalRepository;
    private final PolicyRepository policyRepository;
    private final VehicleRepository vehicleRepository;
    private final CustomerService customerService;
    private final OfficerService officerService;
    private final AddonRepository addonRepository;
    private final ProposalAddonRepository proposalAddonRepository;

    public void add(ProposalReqDto dto, String username) {

        Customer customer = customerService.getByCustomername(username);
        Vehicle vehicle = vehicleRepository.findById(dto.vehicleId())
                        .orElseThrow(() -> new ResourceNotFoundException("Invalid Vehicle"));
        Policy policy = policyRepository.findById(dto.policyId())
                        .orElseThrow(() -> new ResourceNotFoundException("Invalid Policy"));
        List<Addon> addons = addonRepository.findAllById(dto.addonIds());
        double addonPrice =
                addons.stream()
                        .mapToDouble(Addon::getAddon_price)
                        .sum();

        double totalPremium = policy.getPremiumAmount() + addonPrice;
        Proposal proposal = new Proposal();
        proposal.setCustomer(customer);
        proposal.setVehicle(vehicle);
        proposal.setPolicy(policy);
        proposal.setAddonPrice(addonPrice);
        proposal.setTotalPremium(totalPremium);
        proposal.setStatus(ProposalStatus.PENDING);
        proposal = proposalRepository.save(proposal);

        for(Addon addon : addons){
            ProposalAddon proposalAddon = new ProposalAddon();
            proposalAddon.setProposal(proposal);
            proposalAddon.setAddon(addon);
            proposalAddonRepository.save(proposalAddon);
        }
    }

    public List<ProposalRespoDto> getAllByCustomer(String customerUsername) {
        Customer customer=customerService.getByCustomername(customerUsername);
        List<Proposal> list=proposalRepository.getAllByCustomer(customerUsername);
        return list.stream()
                .map(ProposalMapper::mapEntitytoDto)
                .toList();
    }

    public ProposalPendindRespDto getByStatus(String username,int page,int size) {
        officerService.getByOfficername(username);
        Pageable pageable=PageRequest.of(page,size);
        Page<Proposal> pages=proposalRepository.getByStatus(pageable);
        List<Proposal> list=pages.getContent();

        List<ProposalRespoDto> data=list.
                                        stream()
                                        .map(ProposalMapper::mapEntitytoDto)
                                        .toList();
        return new ProposalPendindRespDto(
                pages.getTotalElements(),
                pages.getTotalPages(),
                data
        );
    }

    public void update(int proposalId) {
        Proposal proposal=proposalRepository.findById(proposalId)
                .orElseThrow(()-> new ResourceNotFoundException("Invalid Proposal ID..."));
        Policy policy=proposal.getPolicy();
        policy.setPolicyStatus(PolicyStatus.APPROVED);
        policy.setReviewStatus(ReviewStatus.APPROVED);
        policy.setReviewRemarks("Approved by Officer");
        proposal.setStatus(ProposalStatus.APPROVED);
        policyRepository.save(policy);
        proposalRepository.save(proposal);
    }

    public void updateReject(int proposalId) {
        Proposal proposal=proposalRepository.findById(proposalId)
                .orElseThrow(()-> new ResourceNotFoundException("Invalid Proposal ID..."));
        proposal.setStatus(ProposalStatus.REJECTED);
        Policy policy=proposal.getPolicy();
        policy.setPolicyStatus(PolicyStatus.REJECTED);
        policy.setReviewStatus(ReviewStatus.REJECTED);
        policy.setReviewRemarks("Rejected by Officer");
        policyRepository.save(policy);
        proposalRepository.save(proposal);
    }

    public ProposalPageRespDto activePolicy(String username,int page,int size) {
        Customer customer= customerService.getByCustomername(username);
        Pageable pageable=PageRequest.of(page,size);
        Page<Proposal> pages=proposalRepository.findAll(pageable);
        List<Proposal> list=pages.getContent();

        List<ActivePolicyDto> data=list
                .stream()
                .map(ProposalMapper::mapEntityActiveToDto)
                .toList();
        return new ProposalPageRespDto(
                pages.getTotalElements(),
                pages.getTotalPages(),
                data
        );
    }

    public void softDelete(int id) {
        Proposal proposal=getById(id);
        proposal.setActive(false);
        proposalRepository.save(proposal);
    }

    private Proposal getById(int id) {
        return proposalRepository.findById(id).orElseThrow(()->new ResourceNotFoundException("Invalid Id"));
    }

    public QuoteDto generateQuote(ProposalReqDto dto){
        Policy policy =
                policyRepository.findById(dto.policyId())
                        .orElseThrow(()->new ResourceNotFoundException("Invalid Policy"));
        List<Addon> addons =
                addonRepository.findAllById(dto.addonIds());
        double addonPrice =
                addons.stream()
                        .mapToDouble(Addon::getAddon_price)
                        .sum();
        double totalPremium = policy.getPremiumAmount()+ addonPrice;
        return new QuoteDto(
                policy.getPackageName(),
                policy.getPremiumAmount(),
                addonPrice,
                totalPremium
        );
    }

    public ProposalPendindRespDto getApproved(String username, int page, int size) {
        Pageable pageable=PageRequest.of(page,size);
        Page<Proposal> pages=proposalRepository.getApproved(pageable);
        List<Proposal> list=pages.getContent();

        List<ProposalRespoDto> data=list.
                stream()
                .map(ProposalMapper::mapEntitytoDto)
                .toList();
        return new ProposalPendindRespDto(
                pages.getTotalElements(),
                pages.getTotalPages(),
                data
        );
    }
}
