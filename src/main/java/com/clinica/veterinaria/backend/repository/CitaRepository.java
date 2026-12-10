package com.clinica.veterinaria.backend.repository;

import com.clinica.veterinaria.backend.model.Cita;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CitaRepository extends JpaRepository<Cita, Long> {}