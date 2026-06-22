package com.vms.service;

import com.vms.exception.ResourceNotFoundException;
import com.vms.model.Addon;
import com.vms.repository.AddonRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@AllArgsConstructor
public class AddonService {
    private final AddonRepository addonRepository;

    public Addon getById(int addonId) {
        return addonRepository.findById(addonId)
                .orElseThrow(()-> new ResourceNotFoundException("Invalid Addon ID...."));
    }

    public List<Addon> getAll() {
        return addonRepository.findAll();

    }
}
