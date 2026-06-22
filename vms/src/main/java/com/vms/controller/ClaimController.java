package com.vms.controller;

import com.vms.dto.*;
import com.vms.model.Claim;
import com.vms.service.ClaimService;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.security.Principal;
import java.util.List;

@RestController
@AllArgsConstructor
@RequestMapping("/api/claim")
@CrossOrigin(origins = "http://localhost:5173")

public class ClaimController {

    private final ClaimService claimService;

    @PostMapping("/add")
    public Claim addClaim(@RequestBody ClaimADDDto dto, Principal principal){
        String CustomerUsername= principal.getName();
        return claimService.addClaim(dto,CustomerUsername);
    }


    @GetMapping("/get-claims")
    public List<ClaimCustomerDto> getClaims(Principal principal)
    {
        System.out.println("logged user"+principal.getName());
        String Customerusername= principal.getName();
        return claimService.getClaims(Customerusername);

    }
    @GetMapping("/full/{claimId}")
    public List<ClaimFullDTO> getClaimDetails(@PathVariable int claimId)
    {
        return claimService.getClaimDetails(claimId);
    }

    @GetMapping("/get-pending")
    public ClaimPendingRespDto getPendingClaims(Principal principal,
                                                @RequestParam int page,
                                                @RequestParam  int size)
    {
        String username= principal.getName();
        return claimService.getPendingClaims(username,page,size);
    }

    @PutMapping("/update/approved/{claimId}")
    public void updateApproved(@PathVariable int claimId){
        claimService.updateApproved(claimId);
    }
    @PutMapping("/update/rejected/{claimId}")
    public void updateRejected(@PathVariable int claimId){
        claimService.updateRejected(claimId);
    }

}
