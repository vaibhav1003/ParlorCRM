package com.example.demo.entity;


import jakarta.persistence.*;

@Entity
public class Customer {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String fullName;
    private String phone;

    // Not tied to salon because customers can visit any branch

    // getters and setters
}

