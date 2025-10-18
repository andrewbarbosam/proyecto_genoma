package com.breaze.genomebankapi.controller;

import com.breaze.genomebankapi.entity.Chromosome;
import com.breaze.genomebankapi.service.ChromosomeService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * Controlador para Chromosomes y manejo de secuencias.
 */
@RestController
@RequestMapping("/chromosomes")
public class ChromosomeController {
    private final ChromosomeService service;
    public ChromosomeController(ChromosomeService service) { this.service = service; }

    @GetMapping
    public List<Chromosome> listar(@RequestParam(required = false) Long genomeId) {
        if (genomeId == null) return service.listar();
        return service.listarPorGenome(genomeId);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Chromosome> obtener(@PathVariable Long id) {
        Chromosome c = service.obtener(id);
        if (c == null) return ResponseEntity.notFound().build();
        return ResponseEntity.ok(c);
    }

    @GetMapping("/{id}/sequence")
    public ResponseEntity<String> getSequence(@PathVariable Long id) {
        Chromosome c = service.obtener(id);
        if (c == null) return ResponseEntity.notFound().build();
        return ResponseEntity.ok(c.getSequence());
    }

    @GetMapping("/{id}/sequence/range")
    public ResponseEntity<String> getRange(@PathVariable Long id, @RequestParam int start, @RequestParam int end) {
        Chromosome c = service.obtener(id);
        if (c == null) return ResponseEntity.notFound().build();
        String seq = c.getSequence();
        if (seq == null) return ResponseEntity.noContent().build();
        int s = Math.max(1, start);
        int e = Math.min(end, seq.length());
        if (s > e) return ResponseEntity.badRequest().build();
        return ResponseEntity.ok(seq.substring(s-1, e));
    }

    @PutMapping("/{id}/sequence")
    public ResponseEntity<Void> updateSequence(@PathVariable Long id, @RequestBody SequenceRequest r) {
        Chromosome c = service.obtener(id);
        if (c == null) return ResponseEntity.notFound().build();
        c.setSequence(r.getSequence());
        c.setLength((long) r.getSequence().length());
        service.crear(c);
        return ResponseEntity.noContent().build();
    }

    public static class SequenceRequest {
        private String sequence;
        public String getSequence(){ return sequence; }
        public void setSequence(String sequence){ this.sequence = sequence; }
    }
}
