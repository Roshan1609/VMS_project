package com.vms.controller;

import com.vms.dto.*;
import com.vms.enums.PolicyStatus;
import com.vms.model.Policy;
import com.vms.service.PolicyService;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.security.Principal;
import java.util.List;

@RestController
@AllArgsConstructor
@RequestMapping("/api/policy")
@CrossOrigin(origins = "http://localhost:5173")

public class PolicyController {

    private PolicyService policyService;

    @GetMapping("/all/")
    public PolicyReduxRepoDto getAll(Principal principal,@RequestParam int page,@RequestParam int size){
        String Officerusername= principal.getName();

        return policyService.getAllPolicy(Officerusername,page,size);
    }
    @GetMapping("/all/v2")
    public PolicyRespoDto getAllV2(Principal principal,@RequestParam int page,
                                   @RequestParam int size)
    {
        String adminUsername=principal.getName();
        return policyService.getAllPageandSize(adminUsername,page,size);
    }

    @PostMapping("/add")
    public void add(@Valid @RequestBody PolicyDto policyDto) {

        policyService.add(policyDto);
    }

    @PostMapping("/add/v2/{officerId}")
    public void addPolicyByOfficerId(@Valid @RequestBody PolicyDto policyDto,
                    @PathVariable int officerId) {

        policyService.addPolicyByOfficerId(officerId,policyDto);
    }

    @GetMapping("/getbyusername")
    public List<PolicyDto> getByUsername(Principal principal){
            String username= principal.getName();
            return policyService.getByUsername(username);
    }
    @GetMapping("/getByid")
    public Policy getById(@PathVariable int id){
        return policyService.getById(id);
    }

    @DeleteMapping("/delete/{id}")
    public void delete(@PathVariable int id){
            policyService.delete(id);

    }
    @PutMapping("/update/{id}")
    public void update(@PathVariable int id, @RequestBody Policy policy){

        policyService.update(id,policy);
    }

    @GetMapping("/gettype")
    public List<Policy> getType(@RequestParam PolicyStatus policyStatus){

        return policyService.getType(policyStatus);
    }

    @GetMapping("/get/officername")
    public List<PolicyOfficerDto>  getPolicyByOfficerName(@RequestParam String officeuserrname)
    {
        return policyService.getPolicyByOfficerName(officeuserrname);
    }

    @GetMapping("/policy-officerId/{officerId}")
    public List<PolicyByOfficerIdDto> getPoliciesByOfficer(
            @PathVariable int officerId)
    {
        return policyService.getPoliciesByOfficer(officerId);
    }

    //Stat Api
    @GetMapping("/stat-officer")
    public CoimbinedStatDto getAllStats(Principal principal){
        String Officerusername= principal.getName();
        System.out.println(Officerusername);
        return policyService.getAllStats(Officerusername);
    }

    @GetMapping("/packages")
    public List<PolicyPackageDto> getPackages(){

       return policyService.getPackage();
    }
    @GetMapping("/type-status")
    public AdminAddDto getTypeStatus(Principal principal){
        String adminUsername= principal.getName();
        return policyService.getTypeStatus(adminUsername);
    }


    
}
