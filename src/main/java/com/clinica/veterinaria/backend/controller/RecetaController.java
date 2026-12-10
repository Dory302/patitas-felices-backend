package com.clinica.veterinaria.backend.controller;

import com.clinica.veterinaria.backend.model.Receta;
import com.clinica.veterinaria.backend.repository.RecetaRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/recetas")
@CrossOrigin(origins = "*")
public class RecetaController {

    private final RecetaRepository repository;

    public RecetaController(RecetaRepository repository) {
        this.repository = repository;
    }

    @GetMapping
    public List<Receta> listar() {
        return repository.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Receta> obtenerPorId(@PathVariable Long id) {
        return repository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public Receta crear(@RequestBody Receta receta) {
        receta.setId(null);
        return repository.save(receta);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Receta> actualizar(@PathVariable Long id, @RequestBody Receta receta) {
        if (!repository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }
        receta.setId(id);
        return ResponseEntity.ok(repository.save(receta));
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