package com.clinica.veterinaria.backend.controller;

import com.clinica.veterinaria.backend.model.Sucursal;
import com.clinica.veterinaria.backend.repository.SucursalRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/sucursales")
@CrossOrigin(origins = "*")
public class SucursalController {

    private final SucursalRepository repository;

    public SucursalController(SucursalRepository repository) {
        this.repository = repository;
    }

    @GetMapping
    public List<Sucursal> listar() {
        return repository.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Sucursal> obtenerPorId(@PathVariable Long id) {
        return repository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public Sucursal crear(@RequestBody Sucursal sucursal) {
        sucursal.setId(null);
        return repository.save(sucursal);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Sucursal> actualizar(@PathVariable Long id, @RequestBody Sucursal sucursal) {
        if (!repository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }
        sucursal.setId(id);
        return ResponseEntity.ok(repository.save(sucursal));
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