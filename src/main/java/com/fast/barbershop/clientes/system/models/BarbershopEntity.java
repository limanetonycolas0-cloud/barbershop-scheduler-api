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
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity 
@Table(name = "barbershop")
public class BarbershopEntity {
    
    @Id 
    @GeneratedValue(strategy = GenerationType.UUID)
    private Long id;

    @NotBlank 
    @Column(name = "nome_barbearia", nullable = false)
    private String name;

    @NotBlank 
    @Column(name = "pais", nullable = false)
    @Size(max = 100)
    private String country;

    @NotBlank 
    @Column(name = "cidade", nullable = false)
    @Size(max = 100)
    private String city;

    
    @Column(name = "cep_codigo_postal", nullable = false)
    private String zipCode;

    @NotBlank 
    @Column(name = "horario_abertura", nullable = false)
    @Pattern(regexp = "\\d{5}-?\\d{3}")
    private LocalTime openingTime;

    @NotBlank 
    @Column(name = "horario_fechamento", nullable = false)
    private LocalTime closingTime;

    @NotBlank 
    @Column(nullable = false, unique = true)
    @Pattern(regexp = "\\d{14}")
    public String cnpj;
}