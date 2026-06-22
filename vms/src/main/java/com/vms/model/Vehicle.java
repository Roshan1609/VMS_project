package com.vms.model;

import com.vms.enums.VechileType;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;

import java.time.Instant;

@Entity
@Getter
@Setter
public class Vehicle {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @CreationTimestamp
    private Instant createdAt;

    private String model;
    private String vehicleColor;
    private String vehicleNumber;

    @Enumerated(value = EnumType.STRING)
    private VechileType vehicleType;

    @ManyToOne
    private Customer customer;


}
