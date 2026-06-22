package com.vms.service;

import com.vms.dto.PaymentDto;
import com.vms.enums.PaymentStatus;
import com.vms.exception.ResourceNotFoundException;
import com.vms.mapper.PaymentAddMapper;
import com.vms.model.Payment;
import com.vms.model.Policy;
import com.vms.repository.PaymentRepository;
import com.vms.repository.PolicyRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@AllArgsConstructor
public class PaymentService {

    private final PolicyService policyService;
    private final PolicyRepository policyRepository;
    private final PaymentRepository paymentRepository;
    private final PaymentAddMapper paymentAddMapper;

    public void addPayment(PaymentDto dto,int policy_id) {

        Policy policy=policyService.getById(policy_id);
        Payment paymentList=paymentAddMapper.mapto(dto);
        paymentList.setPolicy(policy);
        paymentList.setPayment_status(PaymentStatus.PENDING);
        paymentRepository.save(paymentList);
    }

    public List<PaymentDto> getPaymentByPolicy(int policyId) {
        Policy policy=policyService.getById(policyId);
        List<Payment> list=paymentRepository.getPaymentBypolicy(policyId);
        return list.stream()
                .map(PaymentAddMapper::mapEnitiytoDto)
                .toList();

    }

    public void updateStatus(int paymentId) {
        Payment payment=paymentRepository.findById(paymentId)
                .orElseThrow(()->new ResourceNotFoundException("Invalid Payment ID...."));
        payment.setPayment_status(PaymentStatus.APPROVED);
    }
}
