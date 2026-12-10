package com.clinica.veterinaria.backend.repository;

import com.clinica.veterinaria.backend.model.Medicamento;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MedicamentoRepository extends JpaRepository<Medicamento, Long> {}