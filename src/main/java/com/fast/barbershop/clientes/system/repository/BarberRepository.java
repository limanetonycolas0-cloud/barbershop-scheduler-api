package com.fast.barbershop.clientes.system.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.fast.barbershop.clientes.system.models.BarberEntity;

@Repository
public interface BarberRepository extends JpaRepository<BarberEntity, Long> {
    boolean existsByPhone(String phoneNumber);
    boolean existsByEmail(String email);
}