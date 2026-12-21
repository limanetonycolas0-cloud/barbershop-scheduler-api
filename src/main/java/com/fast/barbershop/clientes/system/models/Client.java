package com.fast.barbershop.clientes.system.models;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.NotBlank;
import jakarta.persistence.Column;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;
@Getter
@Setter
@Entity 
@Table(name = "clients")
public class Client {

    @Id 
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank
    @Column(name = "nome_completo", nullable = false)
    private String fullName;

    @NotBlank
    @Column(name = "numero_telefone", nullable = false)
    private String phoneNumber;

    @NotBlank
    @Column(name = "email", nullable = false)
    private String email;
}