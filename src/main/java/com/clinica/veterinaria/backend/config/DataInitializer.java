package com.clinica.veterinaria.backend.config;

import com.clinica.veterinaria.backend.model.*;
import com.clinica.veterinaria.backend.repository.*;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class DataInitializer {

    @Bean
    CommandLineRunner cargarDatosIniciales(
            DuenoRepository duenoRepo,
            MascotaRepository mascotaRepo,
            VeterinarioRepository vetRepo,
            CitaRepository citaRepo,
            ServicioRepository servicioRepo,
            MedicamentoRepository medicamentoRepo,
            RecetaRepository recetaRepo,
            SucursalRepository sucursalRepo
    ) {
        return args -> {
            if (duenoRepo.count() == 0) {
                duenoRepo.save(new Dueno(null, "18.452.910-4", "Camila Soto", "+56 9 8412 3390", "camila@correo.cl", "Av. Concha y Toro 1240"));
                duenoRepo.save(new Dueno(null, "17.921.304-k", "Matías Rojas", "+56 9 7781 9021", "matias@correo.cl", "Las Rosas 450"));
            }

            if (mascotaRepo.count() == 0) {
                mascotaRepo.save(new Mascota(null, "Toby", "Perro", "Golden Retriever", 3, 28.5, "Camila Soto"));
                mascotaRepo.save(new Mascota(null, "Misu", "Gato", "Doméstico", 2, 4.2, "Matías Rojas"));
            }

            if (vetRepo.count() == 0) {
                vetRepo.save(new Veterinario(null, "Dra. Valentina Núñez", "Medicina General", "VET-4091", "+56 9 6120 4411", true));
                vetRepo.save(new Veterinario(null, "Dr. Cristóbal Mena", "Cirugía y Traumatología", "VET-5108", "+56 9 5902 7734", true));
            }

            if (servicioRepo.count() == 0) {
                servicioRepo.save(new Servicio(null, "Consulta General", "Evaluación clínica completa del paciente", 22000.0, 30));
                servicioRepo.save(new Servicio(null, "Vacunación Anual", "Aplicación de vacuna vigente y control de peso", 18000.0, 20));
            }

            if (medicamentoRepo.count() == 0) {
                medicamentoRepo.save(new Medicamento(null, "Simparica 20mg", "Zoetis", 15, 13500.0, false));
                medicamentoRepo.save(new Medicamento(null, "Amoxicilina 250mg", "Drag Pharma", 8, 7900.0, true));
            }

            if (citaRepo.count() == 0) {
                citaRepo.save(new Cita(null, "2026-12-15", "10:30", "Control preventivo", "Agendada", "Toby", "Dra. Valentina Núñez"));
            }

            if (recetaRepo.count() == 0) {
                recetaRepo.save(new Receta(null, "2026-12-10", "Toby", "Simparica 20mg", "1 comprimido", "Administrar cada 30 días"));
            }

            if (sucursalRepo.count() == 0) {
                sucursalRepo.save(new Sucursal(null, "Sucursal Puente Alto", "Puente Alto", "Av. Concha y Toro 450", "+56 2 2850 1120", "Lun-Sáb 09:00 a 20:00"));
            }
        };
    }
}