package com.example.demo.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.GeneratedValue;

@Entity
public class Owner {

    @Id
    @GeneratedValue
    private Long id;

    private String name;
    private String email;
}

