package com.breaze.genomebankapi.controller;

import com.breaze.genomebankapi.entity.GeneFunction;
import com.breaze.genomebankapi.service.GeneFunctionService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * Controlador para asociar genes con funciones.
 */
@RestController
@RequestMapping("/genes/{geneId}/functions")
public class GeneFunctionController {
    private final GeneFunctionService service;
    public GeneFunctionController(GeneFunctionService service) { this.service = service; }

    @GetMapping
    public List<GeneFunction> listar(@PathVariable Long geneId) {
        return service.listarPorGene(geneId);
    }

    @PostMapping
    public ResponseEntity<GeneFunction> crear(@PathVariable Long geneId, @RequestBody GeneFunction gf) {
        // Se espera que el cliente incluya gene y function con sus IDs en el body
        return ResponseEntity.ok(service.crear(gf));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long geneId, @PathVariable Long id) {
        service.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}
