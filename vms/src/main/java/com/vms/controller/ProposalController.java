package com.vms.controller;

import com.vms.dto.*;
import com.vms.service.PolicyService;
import com.vms.service.ProposalService;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.security.Principal;
import java.util.List;

@RestController
@AllArgsConstructor
@RequestMapping("/api/proposal")
@CrossOrigin(origins = "http://localhost:5173")

public class ProposalController {

    private final ProposalService proposalService;
    private final PolicyService policyService;

    @PostMapping("/add")
    public void add(@RequestBody ProposalReqDto dto , Principal principal){
            String username= principal.getName();
            proposalService.add(dto,username);
    }

    @GetMapping("/get-customer")
    public List<ProposalRespoDto> getAllByCustomer(Principal principal){
        String customerUsername=principal.getName();
        return proposalService.getAllByCustomer(customerUsername);
    }
    //GET /api/proposal/pending
    @GetMapping("get-pending")
    public ProposalPendindRespDto getByStatus(Principal principal,
                                              @RequestParam int page,
                                              @RequestParam int size){
        String username= principal.getName();
        return proposalService.getByStatus(username,page,size);
    }
    @GetMapping("/get-approved")
    public ProposalPendindRespDto getApproved(Principal principal,
                                              @RequestParam int page,
                                              @RequestParam int size){
        String username= principal.getName();
        return proposalService.getApproved(username,page,size);
    }

    @PutMapping("status/approved/{proposalId}")
    public void update(@PathVariable int proposalId){
        proposalService.update(proposalId);
    }

    @PutMapping("status/rejected/{proposalId}")
    public void updateReject(@PathVariable int proposalId){
        proposalService.updateReject(proposalId);
    }

    @PutMapping("/activate/{proposalId}")
    public void activate(@PathVariable int proposalId){
        policyService.activate(proposalId);
    }

    @GetMapping("/all/policy")
    public ProposalPageRespDto activePolicy(Principal principal, @RequestParam int page, int size){
        String username= principal.getName();
        return proposalService.activePolicy(username,page,size);
    }
    @DeleteMapping("/soft-delete/{id}")
    public void softDelete(@PathVariable int id){
        proposalService.softDelete(id);
    }

    @PostMapping("/quote")
    public QuoteDto quote(
            @RequestBody ProposalReqDto dto){

        return proposalService.generateQuote(dto);
    }


}
