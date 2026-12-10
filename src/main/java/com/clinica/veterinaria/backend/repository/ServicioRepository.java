package com.clinica.veterinaria.backend.repository;

import com.clinica.veterinaria.backend.model.Servicio;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ServicioRepository extends JpaRepository<Servicio, Long> {}