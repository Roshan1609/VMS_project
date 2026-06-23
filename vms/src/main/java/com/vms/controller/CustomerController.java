package com.vms.controller;

import com.vms.dto.CoimbinedStatDto;
import com.vms.dto.CustomerDashboardDto;
import com.vms.dto.CustomerPolicyDto;
import com.vms.dto.CustomerSignupDto;
import com.vms.service.CustomerService;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.security.Principal;
import java.util.List;

@RestController
@AllArgsConstructor
@RequestMapping("/api/customer")
@CrossOrigin(origins = "http://localhost:5173")
public class CustomerController {

    private  final CustomerService customerService;

    @GetMapping("/all-details")
    public List<CustomerPolicyDto> getAllDetails(Principal principal){
        String customerUsername= principal.getName();
        return customerService.getAllDetails(customerUsername);
    }

    @PostMapping("/customer-signup")
    public void  customerSignup(@Valid @RequestBody CustomerSignupDto customerSignupDto)
    {
        customerService.customerSignup(customerSignupDto);
    }

    @GetMapping("/dashboard/{customerId}")
    public CustomerDashboardDto getDashboard(@PathVariable int customerId){
        return customerService.getDashboard(customerId);
    }

    //stat Api
    @GetMapping("/stat-customer")
    public CoimbinedStatDto getAllCustomerStat(Principal principal){
        String customerUserName= principal.getName();
        return customerService.getAllCustomerStat(customerUserName);
    }




}
