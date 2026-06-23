package com.vms.controller;

import com.vms.dto.LoginResponseDto;
import com.vms.dto.TokenDto;
import com.vms.model.User;
import com.vms.service.UserService;
import com.vms.util.JwtUtility;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.security.Principal;

@RestController
@AllArgsConstructor
@RequestMapping("/api/auth")
@CrossOrigin(origins = "http://localhost:5173")
public class AuthController {

    private final UserService userService;
    private final JwtUtility jwtUtility;

    @GetMapping("/login")
    public TokenDto login(Principal principal){
        String username=principal.getName();
        String token= jwtUtility.generateToken(username);
        return new TokenDto(username,token);
    }
    @GetMapping("/get-details")
    public LoginResponseDto getUserdetails(Principal principal)
    {
        User user=(User)userService.loadUserByUsername(principal.getName());
        return new LoginResponseDto(
                user.getId(),
                user.getUsername(),
                user.getRole()
        );
    }


}
