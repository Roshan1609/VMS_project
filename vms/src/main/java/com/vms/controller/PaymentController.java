package com.vms.controller;

import com.vms.dto.PaymentDto;
import com.vms.service.PaymentService;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@AllArgsConstructor
@CrossOrigin(origins = "http://localhost:5173")

public class PaymentController {

    private  final PaymentService paymentService;

    @PostMapping("/api/payment/add/{policyId}")
    public void addPayment(@RequestBody PaymentDto dto,@PathVariable int policyId)
    {

        paymentService.addPayment(dto,policyId);
    }


    @GetMapping("/api/payment/get-policyId/{policyId}")
    public List<PaymentDto> getPaymentByPolicy(@PathVariable int policyId){
        return paymentService.getPaymentByPolicy(policyId);
    }

    @PutMapping("/verify/{paymentId}")
    public void updateStatus(@PathVariable int paymentId){
        paymentService.updateStatus(paymentId);
    }


}
