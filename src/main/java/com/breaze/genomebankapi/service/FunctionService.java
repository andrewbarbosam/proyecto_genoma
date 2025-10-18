package com.breaze.genomebankapi.service;

import com.breaze.genomebankapi.entity.FunctionEntity;
import com.breaze.genomebankapi.repository.FunctionRepository;
import org.springframework.stereotype.Service;
import java.util.List;

/**
 * Servicio para funciones biológicas.
 */
@Service
public class FunctionService {
    private final FunctionRepository repository;
    public FunctionService(FunctionRepository repository) { this.repository = repository; }
    public List<FunctionEntity> listar() { return repository.findAll(); }
    public FunctionEntity crear(FunctionEntity f) { return repository.save(f); }
    public FunctionEntity obtener(Long id) { return repository.findById(id).orElse(null); }
    public FunctionEntity actualizar(Long id, FunctionEntity f) { FunctionEntity ex = repository.findById(id).orElseThrow(); ex.setCode(f.getCode()); ex.setName(f.getName()); ex.setCategory(f.getCategory()); return repository.save(ex); }
    public void eliminar(Long id) { repository.deleteById(id); }
}
