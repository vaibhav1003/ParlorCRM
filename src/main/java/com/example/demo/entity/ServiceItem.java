package com.example.demo.entity;

import jakarta.persistence.*;

@Entity
public class ServiceItem {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String serviceName;
    private double price;

    @ManyToOne
    @JoinColumn(name = "salon_id")
    private Salon salon;

    public void setSalon(Salon salon) {

    }

    // getters and setters
}

