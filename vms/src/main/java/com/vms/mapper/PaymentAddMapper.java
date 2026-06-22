package com.vms.mapper;

import com.vms.dto.PaymentDto;
import com.vms.model.Payment;
import com.vms.model.Policy;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@AllArgsConstructor
public class PaymentAddMapper {
    public Payment mapto(PaymentDto dto) {
        Payment payment=new Payment();
        payment.setAmtPaid(dto.amtPaid());
        payment.setMethod(dto.method());
        payment.setPayment_status(dto.paymentStatus());
        return payment;

    }

    public static PaymentDto mapEnitiytoDto(Payment payment) {
        return new PaymentDto(
                payment.getAmtPaid(),
                payment.getMethod(),
                payment.getPayment_status(),
                payment.getPolicy().getId()
        );
    }
}
