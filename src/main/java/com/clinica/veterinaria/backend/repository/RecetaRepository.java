package com.clinica.veterinaria.backend.repository;

import com.clinica.veterinaria.backend.model.Receta;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RecetaRepository extends JpaRepository<Receta, Long> {}