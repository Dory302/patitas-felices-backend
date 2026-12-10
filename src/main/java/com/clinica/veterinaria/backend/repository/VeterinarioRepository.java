package com.clinica.veterinaria.backend.repository;

import com.clinica.veterinaria.backend.model.Veterinario;
import org.springframework.data.jpa.repository.JpaRepository;

public interface VeterinarioRepository extends JpaRepository<Veterinario, Long> {}