package com.fast.barbershop.clientes.system.models;

import jakarta.persistence.GenerationType;

import java.time.LocalTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

@Entity 
public class BarbershopEntity {
    
    @Id 
    @GeneratedValue(strategy = GenerationType.UUID)
    private Long id;

    @NotBlank 
    @Column(nullable = false)
    private String name;

    @NotBlank 
    @Column(nullable = false)
    @Size(max = 100)
    private String country;

    @NotBlank 
    @Column(nullable = false)
    @Size(max = 100)
    private String city;

    
    @Column(nullable = false)
    private String zipCode;

    @NotBlank 
    @Column(nullable = false)
    @Pattern(regexp = "\\d{5}-?\\d{3}")
    private LocalTime openingTime;

    @NotBlank 
    @Column(nullable = false)
    private LocalTime closingTime;

    @NotBlank 
    @Column(nullable = false, unique = true)
    @Pattern(regexp = "\\d{14}")
    public String cnpj;

}