package com.fast.barbershop.clientes.system.models;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.NotBlank;
import jakarta.persistence.Column;

@Entity 
public class BarberEntity {

    @Id 
    @GeneratedValue(strategy = GenerationType.UUID) 
    private Long id;

    @NotBlank 
    @Column(nullable = false)
    private String name;


    @NotBlank
    @Column(nullable = false)
    private String lastName;

    @NotBlank 
    @Column(nullable = false, unique = true)
    private String email;

    @NotBlank 
    @Column(nullable = false, unique = true)
    private String phoneNumber;
}
