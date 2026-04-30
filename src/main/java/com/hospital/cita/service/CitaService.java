package com.hospital.cita.service;

import com.hospital.cita.entity.Cita;
import java.util.List;
import java.util.Optional;

// Interfaz 
public interface CitaService {

    // Obtener todas las citas
    List<Cita> obtenerTodas();

    // Obtener una cita por ID
    Optional<Cita> obtenerPorId(Long id);

    // Crear una nueva cita
    Cita crear(Cita cita);
}
