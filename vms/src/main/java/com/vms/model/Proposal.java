package com.vms.model;

import com.vms.enums.ProposalStatus;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;

import java.time.Instant;

@Entity
@AllArgsConstructor
@Getter
@Setter
@NoArgsConstructor
public class Proposal {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int proposalId;

    @CreationTimestamp
    private Instant createdAt;

    @ManyToOne
    private Customer customer;

    @ManyToOne
    private Vehicle vehicle;

    @ManyToOne
    private Policy policy;

    @Enumerated(EnumType.STRING)
    private ProposalStatus status;

    private Double addonPrice;

    private Double totalPremium;


    private boolean isActive=true;
}
