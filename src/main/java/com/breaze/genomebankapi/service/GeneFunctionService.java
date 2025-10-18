package com.breaze.genomebankapi.service;

import com.breaze.genomebankapi.entity.GeneFunction;
import com.breaze.genomebankapi.repository.GeneFunctionRepository;
import org.springframework.stereotype.Service;
import java.util.List;

/**
 * Servicio para la relación Gene-Function.
 */
@Service
public class GeneFunctionService {
    private final GeneFunctionRepository repository;
    public GeneFunctionService(GeneFunctionRepository repository) { this.repository = repository; }
    public List<GeneFunction> listarPorGene(Long geneId) { return repository.findByGeneId(geneId); }
    public GeneFunction crear(GeneFunction gf) { return repository.save(gf); }
    public void eliminar(Long id) { repository.deleteById(id); }
}
