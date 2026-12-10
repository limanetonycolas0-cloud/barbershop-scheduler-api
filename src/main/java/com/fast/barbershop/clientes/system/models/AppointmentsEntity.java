package com.fast.barbershop.clientes.system.models;

import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
import jakarta.persistence.Column;

import java.time.LocalDateTime;

import com.fast.barbershop.clientes.system.dto.AppointmentStatus;

@Entity
@Table(name = "appointments")
public class AppointmentsEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY) 
    private Long id;

    @ManyToOne
    @JoinColumn(name = "barber_id")
    private BarbershopEntity barber;

    @NotBlank 
    @Column(name = "data_horario_agendamento", nullable = false) 
    private LocalDateTime scheduledAt;

    
    @Enumerated(EnumType.STRING)
    @Column(name = "status", nullable = false)
    private AppointmentStatus status;

    @Column(name = "observacoes")
    private String notes;

}