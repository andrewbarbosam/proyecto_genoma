package com.breaze.genomebankapi.controller;

import com.breaze.genomebankapi.entity.FunctionEntity;
import com.breaze.genomebankapi.service.FunctionService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * Controlador para funciones biológicas.
 */
@RestController
@RequestMapping("/functions")
public class FunctionController {
    private final FunctionService service;
    public FunctionController(FunctionService service) { this.service = service; }

    @GetMapping
    public List<FunctionEntity> listar() { return service.listar(); }

    @GetMapping("/{id}")
    public ResponseEntity<FunctionEntity> obtener(@PathVariable Long id) {
        FunctionEntity f = service.obtener(id);
        if (f == null) return ResponseEntity.notFound().build();
        return ResponseEntity.ok(f);
    }

    @PostMapping
    public ResponseEntity<FunctionEntity> crear(@RequestBody FunctionEntity f) {
        return ResponseEntity.ok(service.crear(f));
    }

    @PutMapping("/{id}")
    public ResponseEntity<FunctionEntity> actualizar(@PathVariable Long id, @RequestBody FunctionEntity f) {
        return ResponseEntity.ok(service.actualizar(id, f));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        service.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}
