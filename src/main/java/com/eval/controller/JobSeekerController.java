package com.eval.controller;

import com.eval.dto.SignUpDto;
import com.eval.service.JobSeekerService;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@AllArgsConstructor
@RequestMapping("/api/jobseeker")
public class JobSeekerController {
    private final JobSeekerService jobSeekerService;

    @PostMapping("/register")
    public void register(@RequestBody SignUpDto dto)
    {
        jobSeekerService.register(dto);
    }
}
