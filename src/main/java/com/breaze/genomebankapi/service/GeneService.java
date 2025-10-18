package com.breaze.genomebankapi.service;

import com.breaze.genomebankapi.entity.Gene;
import com.breaze.genomebankapi.repository.GeneRepository;
import org.springframework.stereotype.Service;
import java.util.List;

/**
 * Servicio para Genes.
 */
@Service
public class GeneService {
    private final GeneRepository repository;
    public GeneService(GeneRepository repository) { this.repository = repository; }

    public List<Gene> listar() { return repository.findAll(); }
    public List<Gene> listarPorChromosome(Long chromosomeId) { return repository.findByChromosomeId(chromosomeId); }
    public Gene crear(Gene g) { return repository.save(g); }
    public Gene obtener(Long id) { return repository.findById(id).orElse(null); }
    public Gene actualizar(Long id, Gene g) { Gene ex = repository.findById(id).orElseThrow(); ex.setSymbol(g.getSymbol()); ex.setStart(g.getStart()); ex.setEnd(g.getEnd()); ex.setStrand(g.getStrand()); ex.setSequence(g.getSequence()); return repository.save(ex); }
    public void eliminar(Long id) { repository.deleteById(id); }
}
