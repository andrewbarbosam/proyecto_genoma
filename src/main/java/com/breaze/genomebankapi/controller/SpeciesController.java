package com.breaze.genomebankapi.controller;

import com.breaze.genomebankapi.entity.Species;
import com.breaze.genomebankapi.service.SpeciesService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * Controlador para Species (rutas públicas, sin seguridad en esta versión).
 */
@RestController
@RequestMapping("/species")
public class SpeciesController {

    private final SpeciesService service;
    public SpeciesController(SpeciesService service) { this.service = service; }

    @GetMapping
    public List<Species> listar() { return service.listar(); }

    @GetMapping("/{id}")
    public ResponseEntity<Species> obtener(@PathVariable Long id) {
        Species s = service.obtener(id);
        if (s == null) return ResponseEntity.notFound().build();
        return ResponseEntity.ok(s);
    }

    @PostMapping
    public ResponseEntity<Species> crear(@RequestBody Species s) {
        return ResponseEntity.ok(service.crear(s));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Species> actualizar(@PathVariable Long id, @RequestBody Species s) {
        return ResponseEntity.ok(service.actualizar(id, s));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        service.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}
