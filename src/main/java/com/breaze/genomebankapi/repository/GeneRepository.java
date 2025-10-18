package com.breaze.genomebankapi.repository;

import com.breaze.genomebankapi.entity.Gene;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface GeneRepository extends JpaRepository<Gene, Long> {
    List<Gene> findByChromosomeId(Long chromosomeId);
}
