package com.example.demo.entity;

import jakarta.persistence.*;

@Entity
public class Staff {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String staffName;
    private String role; // e.g. "Stylist", "Cleaner", "Manager"

    @ManyToOne
    @JoinColumn(name = "salon_id")
    private Salon salon;

    // getters and setters
}

