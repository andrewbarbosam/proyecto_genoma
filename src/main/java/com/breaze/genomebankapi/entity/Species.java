package com.breaze.genomebankapi.entity;

import jakarta.persistence.*;
import java.util.List;

/**
 * Entidad Species: representa una especie biológica.
 */
@Entity
@Table(name = "species")
public class Species {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "scientific_name", nullable = false, unique = true)
    private String scientificName;

    @Column(name = "common_name")
    private String commonName;

    @OneToMany(mappedBy = "species", cascade = CascadeType.ALL)
    private List<Genome> genomes;

    public Species() {}

    // Getters y setters...
    public Long getId() { return id; }
    public String getScientificName() { return scientificName; }
    public String getCommonName() { return commonName; }
    public List<Genome> getGenomes() { return genomes; }
    public void setId(Long id) { this.id = id; }
    public void setScientificName(String scientificName) { this.scientificName = scientificName; }
    public void setCommonName(String commonName) { this.commonName = commonName; }
    public void setGenomes(List<Genome> genomes) { this.genomes = genomes; }
}
