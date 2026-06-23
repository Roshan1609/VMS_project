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
    public PolicyReduxRepoDto getAll(@RequestParam int page,@RequestParam int size){

        return policyService.getAllPolicy(page,size);
    }
    @GetMapping("/all/v2")
    public PolicyRespoDto getAllV2(@RequestParam int page,
                                   @RequestParam int size)
    {

        return policyService.getAllPageAndSize(page,size);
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
            String userName= principal.getName();
            return policyService.getByUsername(userName);
    }
    @GetMapping("/getByid/{id}")
    public Policy getById(@PathVariable int id){
        return policyService.getById(id);
    }

    @DeleteMapping("/delete/{id}")
    public void delete(@PathVariable int id){
            policyService.delete(id);

    }


    @GetMapping("/gettype")
    public List<Policy> getType(@RequestParam PolicyStatus policyStatus){

        return policyService.getType(policyStatus);
    }

    @GetMapping("/get/officername")
    public List<PolicyOfficerDto>  getPolicyByOfficerName(@RequestParam String officeUserName)
    {
        return policyService.getPolicyByOfficerName(officeUserName);
    }

    @GetMapping("/policy-officerId/{officerId}")
    public List<PolicyByOfficerIdDto> getPoliciesByOfficer(
            @PathVariable int officerId)
    {
        return policyService.getPoliciesByOfficer(officerId);
    }

    //Stat Api
    @GetMapping("/stat-officer")
    public CoimbinedStatDto getAllStats(){

        return policyService.getAllStats();
    }

    @GetMapping("/packages")
    public List<PolicyPackageDto> getPackages(){

       return policyService.getPackage();
    }
    @GetMapping("/type-status")
    public AdminAddDto getTypeStatus(){
        return policyService.getTypeStatus();
    }


    
}
