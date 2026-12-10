package com.clinica.veterinaria.backend.repository;

import com.clinica.veterinaria.backend.model.Sucursal;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SucursalRepository extends JpaRepository<Sucursal, Long> {}