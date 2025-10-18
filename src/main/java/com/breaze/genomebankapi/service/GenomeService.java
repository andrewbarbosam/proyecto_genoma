package com.breaze.genomebankapi.service;

import com.breaze.genomebankapi.entity.Genome;
import com.breaze.genomebankapi.repository.GenomeRepository;
import org.springframework.stereotype.Service;
import java.util.List;

/**
 * Servicio para Genomes.
 */
@Service
public class GenomeService {
    private final GenomeRepository repository;
    public GenomeService(GenomeRepository repository) { this.repository = repository; }
    public List<Genome> listar() { return repository.findAll(); }
    public List<Genome> listarPorSpecies(Long speciesId) { return repository.findBySpeciesId(speciesId); }
    public Genome crear(Genome g) { return repository.save(g); }
    public Genome obtener(Long id) { return repository.findById(id).orElse(null); }
    public Genome actualizar(Long id, Genome g) { Genome ex = repository.findById(id).orElseThrow(); ex.setVersionTag(g.getVersionTag()); return repository.save(ex); }
    public void eliminar(Long id) { repository.deleteById(id); }
}
