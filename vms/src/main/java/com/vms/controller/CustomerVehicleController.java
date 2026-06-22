package com.vms.controller;


import com.vms.dto.CustomerVehicleDto;
import com.vms.service.VehicleService;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@AllArgsConstructor
@RequestMapping("/api/policy")
@CrossOrigin(origins = "http://localhost:5173")

public class CustomerVehicleController {
    private VehicleService vehicleService;

        @GetMapping("/get-customername")
        public List<CustomerVehicleDto> getVehicleByCustomername(@RequestParam String customername){
            return vehicleService.getVehicleByCustomername(customername);
        }



}
