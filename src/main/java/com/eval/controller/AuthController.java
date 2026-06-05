package com.eval.controller;

import com.eval.dto.SignUpDto;
import com.eval.dto.TokenDto;
import com.eval.service.JobSeekerService;
import com.eval.util.JwtUtility;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.security.Principal;

@RestController
@AllArgsConstructor
@RequestMapping("/api/auth")
public class AuthController {


    private final JwtUtility jwtUtility;

    @GetMapping("/login")
    public TokenDto login(Principal principal){
        String username=principal.getName();
        String token = jwtUtility.generateToken(username);
        return new TokenDto(username,token);
    }

}
