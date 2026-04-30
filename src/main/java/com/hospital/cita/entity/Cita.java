package com.hospital.cita.entity;

import jakarta.persistence.*;

// Entidad que representa una cita médica
@Entity
@Table(name = "citas")
public class Cita {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Nombre del paciente
    @Column(nullable = false)
    private String paciente;

    // Fecha de la cita
    @Column(nullable = false)
    private String fecha;

    // Motivo de la consulta
    @Column(nullable = false)
    private String motivo;

    // Estado de la cita (Programada, Completada, Cancelada, etc.)
    @Column(nullable = false)
    private String estado;

    // comentario 

    // Constructor por defecto
    public Cita() {
    }

    

    // Constructor con parámetros
    public Cita(String paciente, String fecha, String motivo, String estado) {
        this.paciente = paciente;
        this.fecha = fecha;
        this.motivo = motivo;
        this.estado = estado;
    }

    // Getters y Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getPaciente() {
        return paciente;
    }

    public void setPaciente(String paciente) {
        this.paciente = paciente;
    }

    public String getFecha() {
        return fecha;
    }

    public void setFecha(String fecha) {
        this.fecha = fecha;
    }

    public String getMotivo() {
        return motivo;
    }

    public void setMotivo(String motivo) {
        this.motivo = motivo;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }
}
