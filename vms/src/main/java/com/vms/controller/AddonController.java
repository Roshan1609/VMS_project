package com.vms.controller;

import com.vms.model.Addon;
import com.vms.service.AddonService;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@AllArgsConstructor
@RequestMapping("/api/addon")
@CrossOrigin(origins = "http://localhost:5173")

public class AddonController {

    private final AddonService addonService;

    @GetMapping("/all")
    public List<Addon> getAll() {
        return addonService.getAll();
    }
}
