package com.clinica.veterinaria.backend.controller;

import com.clinica.veterinaria.backend.model.Dueno;
import com.clinica.veterinaria.backend.repository.DuenoRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/duenos")
@CrossOrigin(origins = "*")
public class DuenoController {

    private final DuenoRepository repository;

    public DuenoController(DuenoRepository repository) {
        this.repository = repository;
    }

    @GetMapping
    public List<Dueno> listar() {
        return repository.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Dueno> obtenerPorId(@PathVariable Long id) {
        return repository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public Dueno crear(@RequestBody Dueno dueno) {
        dueno.setId(null);
        return repository.save(dueno);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Dueno> actualizar(@PathVariable Long id, @RequestBody Dueno dueno) {
        if (!repository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }
        dueno.setId(id);
        return ResponseEntity.ok(repository.save(dueno));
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