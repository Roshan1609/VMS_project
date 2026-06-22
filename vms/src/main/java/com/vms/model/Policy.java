package com.vms.model;

import com.vms.enums.PackageName;
import com.vms.enums.PolicyStatus;
import com.vms.enums.ReviewStatus;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;

import java.time.Instant;

@Entity
@Setter
@Getter
public class Policy {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private  int id;
    @CreationTimestamp
    private Instant endDate;

    @Enumerated(EnumType.STRING)
    private PackageName packageName;

    @Enumerated(EnumType.STRING)
    private PolicyStatus policyStatus;

    @Column(nullable = false)
    private  double premiumAmount;
    @Column(nullable = false)
    private String reviewRemarks;

    @Enumerated(EnumType.STRING)
    private ReviewStatus reviewStatus;
    @CreationTimestamp
    private Instant startDate;

    @ManyToOne
    private Customer customer;

    @ManyToOne
    private Officer officer;

    @ManyToOne
    private Vehicle vehicle;

}
