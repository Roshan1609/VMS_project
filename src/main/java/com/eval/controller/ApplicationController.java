package com.eval.controller;

import com.eval.dto.ApplicationRespPageDto;
import com.eval.service.ApplicationService;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.security.Principal;

@RestController
@AllArgsConstructor
@RequestMapping("/api/apply")

public class ApplicationController {
    private final ApplicationService applicationService;

    @PostMapping("/add/{jobId}")
    public void addSeekerJob(Principal principal,@PathVariable int jobId){
        String username= principal.getName();
        applicationService.addSeekerjob(username,jobId);
    }

    @GetMapping("/all")
    public ApplicationRespPageDto getAll(@RequestParam(defaultValue = "0",required = false) int page,
                                         @RequestParam (defaultValue = "0",required = false) int size,
                                         Principal principal){
        String username= principal.getName();
        return applicationService.getAll(page,size,username);
    }

}
