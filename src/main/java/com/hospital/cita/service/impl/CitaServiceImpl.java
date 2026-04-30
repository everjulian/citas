package com.hospital.cita.service.impl;

import com.hospital.cita.entity.Cita;
import com.hospital.cita.repository.CitaRepository;
import com.hospital.cita.service.CitaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

// Implementación 
@Service
public class CitaServiceImpl implements CitaService {

    @Autowired
    private CitaRepository citaRepository;

    // Obtener 
    @Override
    public List<Cita> obtenerTodas() {
        return citaRepository.findAll();
    }

    // Obtener una cita por su ID
    @Override
    public Optional<Cita> obtenerPorId(Long id) {
        return citaRepository.findById(id);
    }

    // Crear una nueva cita
    @Override
    public Cita crear(Cita cita) {
        return citaRepository.save(cita);
    }
}
