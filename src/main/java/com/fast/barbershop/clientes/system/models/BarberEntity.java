package com.fast.barbershop.clientes.system.models;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;
import jakarta.persistence.Column;
import jakarta.persistence.Table;

@Getter
@Setter
@Entity 
@Table(name = "barbers")
public class BarberEntity {

    @Id 
    @GeneratedValue(strategy = GenerationType.UUID) 
    private Long id;

    @NotBlank 
    @Column(name = "nome_completo", nullable = false)
    private String fullName;

    @NotBlank 
    @Column(nullable = false, unique = true)
    private String email;

    @NotBlank 
    @Column(name = "numero_telefone", nullable = false, unique = true)
    private String phoneNumber;
}