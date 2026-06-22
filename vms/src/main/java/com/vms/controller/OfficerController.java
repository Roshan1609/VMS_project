package com.vms.controller;

import com.vms.dto.CoimbinedStatDto;
import com.vms.dto.OfficerSignupDto;
import com.vms.dto.PolicyOfficerStatRespDto;
import com.vms.service.OfficerService;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.security.Principal;

@RestController
@AllArgsConstructor
@RequestMapping("/api/officer")
@CrossOrigin(origins = "http://localhost:5173")
public class OfficerController {
    private final OfficerService officerService;

    @PostMapping("/add")
    public void add(@Valid @RequestBody OfficerSignupDto dto){
        officerService.add(dto);
    }

    @GetMapping("/policy/stat")
    public PolicyOfficerStatRespDto policyByOfficerStat(){
        return officerService.policyByOfficerStat();
    }

    @GetMapping("/admin-stat")
    public CoimbinedStatDto getAllData(Principal principal){
        String adminUsername= principal.getName();
        return officerService.getAllData(adminUsername);
    }


}
