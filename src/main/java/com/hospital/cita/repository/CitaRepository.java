package com.hospital.cita.repository;

import com.hospital.cita.entity.Cita;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

//entidad Cita en la base de datos
@Repository
public interface CitaRepository extends JpaRepository<Cita, Long> {
}
