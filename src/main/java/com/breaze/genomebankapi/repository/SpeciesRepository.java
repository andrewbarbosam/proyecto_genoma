package com.breaze.genomebankapi.repository;

import com.breaze.genomebankapi.entity.Species;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SpeciesRepository extends JpaRepository<Species, Long> {}
