package com.clinica.veterinaria.backend.repository;

import com.clinica.veterinaria.backend.model.Mascota;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MascotaRepository extends JpaRepository<Mascota, Long> {}