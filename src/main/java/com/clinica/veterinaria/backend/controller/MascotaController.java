package com.clinica.veterinaria.backend.controller;

import com.clinica.veterinaria.backend.model.Mascota;
import com.clinica.veterinaria.backend.repository.MascotaRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/mascotas")
@CrossOrigin(origins = "*")
public class MascotaController {

    private final MascotaRepository repository;

    public MascotaController(MascotaRepository repository) {
        this.repository = repository;
    }

    @GetMapping
    public List<Mascota> listar() {
        return repository.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Mascota> obtenerPorId(@PathVariable Long id) {
        return repository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public Mascota crear(@RequestBody Mascota mascota) {
        mascota.setId(null);
        return repository.save(mascota);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Mascota> actualizar(@PathVariable Long id, @RequestBody Mascota mascota) {
        if (!repository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }
        mascota.setId(id);
        return ResponseEntity.ok(repository.save(mascota));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        if (!repository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }
        repository.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}