package com.breaze.genomebankapi.service;

import com.breaze.genomebankapi.entity.Chromosome;
import com.breaze.genomebankapi.repository.ChromosomeRepository;
import org.springframework.stereotype.Service;
import java.util.List;

/**
 * Servicio para Chromosomes.
 */
@Service
public class ChromosomeService {
    private final ChromosomeRepository repository;
    public ChromosomeService(ChromosomeRepository repository) { this.repository = repository; }

    public List<Chromosome> listar() { return repository.findAll(); }
    public List<Chromosome> listarPorGenome(Long genomeId) { return repository.findByGenomeId(genomeId); }
    public Chromosome crear(Chromosome c) {
        if (c.getSequence()!=null && c.getLength()!=null && c.getSequence().length()!=c.getLength()) {
            throw new IllegalArgumentException("La longitud indicada no coincide con la longitud de la secuencia");
        }
        if (c.getSequence()!=null) c.setLength((long)c.getSequence().length());
        return repository.save(c);
    }
    public Chromosome obtener(Long id) { return repository.findById(id).orElse(null); }
    public Chromosome actualizar(Long id, Chromosome c) { Chromosome ex = repository.findById(id).orElseThrow(); ex.setName(c.getName()); ex.setSequence(c.getSequence()); ex.setLength(c.getLength()); return repository.save(ex); }
    public void eliminar(Long id) { repository.deleteById(id); }
}
