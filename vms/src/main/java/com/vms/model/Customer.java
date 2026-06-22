package com.vms.model;


import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
public class Customer {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    @Column(nullable = false)
    private String name;
    private String phone;
    private String address;
    private String dob;

    @OneToOne(cascade = CascadeType.ALL)
    private User user;

    private String idpath;
}
