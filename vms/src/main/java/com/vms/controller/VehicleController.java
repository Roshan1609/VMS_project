package com.vms.controller;

import com.vms.dto.VechileReqDto;
import com.vms.dto.VehicleInsuranceDto;
import com.vms.model.Vehicle;
import com.vms.service.VehicleService;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.security.Principal;
import java.util.List;

@RestController
@AllArgsConstructor
@RequestMapping("/api/vehicle")
@CrossOrigin(origins = "http://localhost:5173")

public class VehicleController {
    private  final VehicleService vehicleService;

    @GetMapping("/insurance/{vehicleNumber}")
    public List<VehicleInsuranceDto> getVehicleInsurance(@PathVariable String vehicleNumber)
    {
        return vehicleService.getVehicleInsurance(vehicleNumber);
    }

    @PostMapping("/add")
    public void add(@Valid @RequestBody VechileReqDto dto, Principal principal){
        String username=principal.getName();
        vehicleService.add(dto,username);
    }
    @GetMapping("/all")
    public List<Vehicle> getAll(Principal principal)

    {
        String customerUsername= principal.getName();
           return vehicleService.getAll(customerUsername);
    }

}
