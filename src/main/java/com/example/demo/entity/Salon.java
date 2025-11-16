package com.example.demo.entity;

import jakarta.persistence.*;
import java.util.List;

@Entity
public class Salon {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String salonName;
    private String address;
    private String phone;

    @ManyToOne
    @JoinColumn(name = "owner_id")
    private Owner owner;

    @OneToMany(mappedBy = "salon", cascade = CascadeType.ALL)
    private List<ServiceItem> services;

    @OneToMany(mappedBy = "salon", cascade = CascadeType.ALL)
    private List<Staff> staff;

    @OneToMany(mappedBy = "salon", cascade = CascadeType.ALL)
    private List<Bill> bills;

    // getters and setters
}

