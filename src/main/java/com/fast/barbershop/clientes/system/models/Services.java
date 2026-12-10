package com.fast.barbershop.clientes.system.models;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;

@Entity
@Table(name = "barbershop_services")
public class Services {

    @NotBlank
    @Column(name = "nome_servico")
    private String name;

    @NotBlank
    @Column(name = "descricao")
    private String description;

    @NotBlank
    @Column(name = "preco")
    private String price;
}