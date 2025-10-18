package com.breaze.genomebankapi.entity;

import jakarta.persistence.*;
import java.util.List;

/**
 * Entidad Genome: pertenece a una especie y contiene cromosomas.
 */
@Entity
@Table(name = "genomes")
public class Genome {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "version_tag", nullable = false)
    private String versionTag;

    @ManyToOne
    @JoinColumn(name = "species_id")
    private Species species;

    @OneToMany(mappedBy = "genome", cascade = CascadeType.ALL)
    private List<Chromosome> chromosomes;

    public Genome() {}

    // Getters y setters...
    public Long getId() { return id; }
    public String getVersionTag() { return versionTag; }
    public Species getSpecies() { return species; }
    public List<Chromosome> getChromosomes() { return chromosomes; }
    public void setId(Long id) { this.id = id; }
    public void setVersionTag(String versionTag) { this.versionTag = versionTag; }
    public void setSpecies(Species species) { this.species = species; }
    public void setChromosomes(List<Chromosome> chromosomes) { this.chromosomes = chromosomes; }
}
