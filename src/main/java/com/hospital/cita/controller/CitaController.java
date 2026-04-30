package com.hospital.cita.controller;

import com.hospital.cita.entity.Cita;
import com.hospital.cita.service.CitaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Optional;

// Controlador REST para gestionar las citas médicas
@RestController
@RequestMapping("/api/citas")
public class CitaController {

    @Autowired
    private CitaService citaService;

    // Listar todas las citas
    @GetMapping
    public ResponseEntity<List<Cita>> listarTodas() {
        List<Cita> citas = citaService.obtenerTodas();
        return ResponseEntity.ok(citas);
    }

    //  Obtener una cita por ID
    @GetMapping("/{id}")
    public ResponseEntity<Cita> obtenerPorId(@PathVariable Long id) {
        Optional<Cita> cita = citaService.obtenerPorId(id);
        if (cita.isPresent()) {
            return ResponseEntity.ok(cita.get());
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    //  Crear una nueva cita
    @PostMapping
    public ResponseEntity<Cita> crear(@RequestBody Cita cita) {
        Cita citaCreada = citaService.crear(cita);
        return ResponseEntity.status(HttpStatus.CREATED).body(citaCreada);
    }
}
