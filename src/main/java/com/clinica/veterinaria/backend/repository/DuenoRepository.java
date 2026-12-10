package com.clinica.veterinaria.backend.repository;

import com.clinica.veterinaria.backend.model.Dueno;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DuenoRepository extends JpaRepository<Dueno, Long> {}