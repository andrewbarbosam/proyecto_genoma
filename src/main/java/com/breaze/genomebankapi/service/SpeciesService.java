package com.breaze.genomebankapi.service;

import com.breaze.genomebankapi.entity.Species;
import com.breaze.genomebankapi.repository.SpeciesRepository;
import org.springframework.stereotype.Service;
import java.util.List;

/**
 * Servicio para Species: validaciones simples y acceso al repositorio.
 */
@Service
public class SpeciesService {
    private final SpeciesRepository repository;
    public SpeciesService(SpeciesRepository repository) { this.repository = repository; }

    public List<Species> listar() { return repository.findAll(); }
    public Species obtener(Long id) { return repository.findById(id).orElse(null); }
    public Species crear(Species s) { return repository.save(s); }
    public Species actualizar(Long id, Species s) {
        Species ex = repository.findById(id).orElseThrow();
        ex.setScientificName(s.getScientificName());
        ex.setCommonName(s.getCommonName());
        return repository.save(ex);
    }
    public void eliminar(Long id) { repository.deleteById(id); }
}
