package com.eval.controller;

import com.eval.dto.CreateJobRequest;
import com.eval.dto.JobRespoPageDto;
import com.eval.dto.JobResponse;
import com.eval.service.JobService;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import lombok.Getter;
import org.springframework.security.access.method.P;
import org.springframework.web.bind.annotation.*;

import java.security.Principal;
import java.util.List;

@RestController
@AllArgsConstructor
@RequestMapping("/api/job")
public class JobController {
    private final JobService jobService;

    @PostMapping("/add-job/{employerId}")
    public void addJob(Principal principal,
                       @Valid @RequestBody CreateJobRequest dto,
                       @PathVariable int employerId){
        String username= principal.getName();
        jobService.addJob(dto,employerId,username);
    }
    @GetMapping("get-all")
    public JobRespoPageDto all(
                                 @RequestParam(defaultValue = "0",required = false) int page,
                                 @RequestParam (defaultValue = "0",required = false)int size){
        return jobService.all(page,size);
    }

}
