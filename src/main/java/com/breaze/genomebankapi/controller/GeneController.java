package com.breaze.genomebankapi.controller;

import com.breaze.genomebankapi.entity.Gene;
import com.breaze.genomebankapi.service.GeneService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * Controlador para Genes.
 */
@RestController
@RequestMapping("/genes")
public class GeneController {
    private final GeneService service;
    public GeneController(GeneService service) { this.service = service; }

    @GetMapping
    public List<Gene> listar(@RequestParam(required = false) Long chromosomeId) {
        if (chromosomeId == null) return service.listar();
        return service.listarPorChromosome(chromosomeId);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Gene> obtener(@PathVariable Long id) {
        Gene g = service.obtener(id);
        if (g == null) return ResponseEntity.notFound().build();
        return ResponseEntity.ok(g);
    }

    @PostMapping
    public ResponseEntity<Gene> crear(@RequestBody Gene g) {
        return ResponseEntity.ok(service.crear(g));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Gene> actualizar(@PathVariable Long id, @RequestBody Gene g) {
        return ResponseEntity.ok(service.actualizar(id, g));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        service.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}
