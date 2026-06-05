package com.eval.controller;

import com.eval.dto.EmployeeSignupDto;
import com.eval.service.EmployerService;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@AllArgsConstructor
@RequestMapping("api/employer")
public class EmployerController {
    private final EmployerService employerService;

    @PostMapping("/signup")
    public void signup(@RequestBody EmployeeSignupDto dto){

        employerService.signup(dto);
    }
}
