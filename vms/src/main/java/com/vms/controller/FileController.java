package com.vms.controller;

import com.vms.service.OfficerService;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.security.Principal;

@RestController
@AllArgsConstructor
@RequestMapping("/api/file")
@CrossOrigin(origins = "http://localhost:5173")
public class FileController {

    private final OfficerService officerService;

    @PostMapping("/officer/upload")
    public void upload(Principal principal,
                       @RequestParam("file")MultipartFile file) throws IOException {
        String username= principal.getName();
        officerService.upload(username,file);
    }

    @PostMapping("/claim/upload")
    public void claimUpload(Principal principal,
                       @RequestParam("file")MultipartFile file) throws IOException {
        String username= principal.getName();
        officerService.claimUpload(username,file);
    }

}
