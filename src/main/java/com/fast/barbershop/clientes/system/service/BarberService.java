package com.fast.barbershop.clientes.system.service;

import org.springframework.stereotype.Service;

import com.fast.barbershop.clientes.system.models.BarberEntity;
import com.fast.barbershop.clientes.system.repository.BarberRepository;

@Service
public class BarberService {

    private final BarberRepository barberRepository;

    public BarberService(BarberRepository barberRepository){
        this.barberRepository = barberRepository;
    }
    
    public void registerBarber(BarberEntity barber){
        if(barberRepository.existsByEmail(barber.getPhoneNumber()) || barberRepository.existsByPhone(barber.getEmail())){
            throw new RuntimeException("Barbeiro já cadastrado");
        }

        barberRepository.save(barber);
    }

}