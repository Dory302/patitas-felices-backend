package com.clinica.veterinaria.backend.controller;

import com.clinica.veterinaria.backend.model.Veterinario;
import com.clinica.veterinaria.backend.repository.VeterinarioRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/veterinarios")
@CrossOrigin(origins = "*")
public class VeterinarioController {

    private final VeterinarioRepository repository;

    public VeterinarioController(VeterinarioRepository repository) {
        this.repository = repository;
    }

    @GetMapping
    public List<Veterinario> listar() {
        return repository.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Veterinario> obtenerPorId(@PathVariable Long id) {
        return repository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public Veterinario crear(@RequestBody Veterinario veterinario) {
        veterinario.setId(null);
        return repository.save(veterinario);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Veterinario> actualizar(@PathVariable Long id, @RequestBody Veterinario veterinario) {
        if (!repository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }
        veterinario.setId(id);
        return ResponseEntity.ok(repository.save(veterinario));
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