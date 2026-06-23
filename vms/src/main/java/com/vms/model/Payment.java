package com.vms.model;

import com.vms.enums.PaymentMethod;
import com.vms.enums.PaymentStatus;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;

import java.time.Instant;

@Entity
@Getter
@Setter
public class Payment {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    private Double amtPaid;

    @Enumerated(value = EnumType.STRING)
    private PaymentMethod method;

    @Enumerated(value = EnumType.STRING)
    private PaymentStatus paymentStatus;

    @CreationTimestamp
    private Instant date;

    @ManyToOne
    private Policy policy;
}
