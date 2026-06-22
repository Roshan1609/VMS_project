package com.vms.model;

import com.vms.enums.ClaimStatus;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;

import java.time.Instant;

@Entity
@Getter
@Setter
public class Claim {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    private String claim_desc;
    private Double amount;

    @Enumerated(value=EnumType.STRING)
    private ClaimStatus claim_status;

    @CreationTimestamp
    private Instant date;

    @ManyToOne
    private Policy policy;

    @ManyToOne
    private Proposal proposal;

    private String idpath;
}
