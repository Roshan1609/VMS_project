package com.vms.dto;

import com.vms.enums.PaymentMethod;
import com.vms.enums.PaymentStatus;

public record PaymentDto(

         Double amtPaid,
         PaymentMethod method,
         PaymentStatus paymentStatus,
         int policyId
) {
}
