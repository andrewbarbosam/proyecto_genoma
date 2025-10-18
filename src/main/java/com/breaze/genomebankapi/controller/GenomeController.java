package com.breaze.genomebankapi.controller;

import com.breaze.genomebankapi.entity.Genome;
import com.breaze.genomebankapi.service.GenomeService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * Controlador para Genomes.
 */
@RestController
@RequestMapping("/genomes")
public class GenomeController {
    private final GenomeService service;
    public GenomeController(GenomeService service) { this.service = service; }

    @GetMapping
    public List<Genome> listar(@RequestParam(required = false) Long speciesId) {
        if (speciesId == null) return service.listar();
        return service.listarPorSpecies(speciesId);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Genome> obtener(@PathVariable Long id) {
        Genome g = service.obtener(id);
        if (g == null) return ResponseEntity.notFound().build();
        return ResponseEntity.ok(g);
    }

    @PostMapping
    public ResponseEntity<Genome> crear(@RequestBody Genome g) {
        return ResponseEntity.ok(service.crear(g));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Genome> actualizar(@PathVariable Long id, @RequestBody Genome g) {
        return ResponseEntity.ok(service.actualizar(id, g));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        service.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}
