package com.breaze.genomebankapi.entity;

import jakarta.persistence.*;
/**
 * Entidad Chromosome: contiene nombre, longitud (pares de bases) y secuencia ACGTN.
 */
@Entity
@Table(name = "chromosomes")
public class Chromosome {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name;

    @Column(name = "length_bp", nullable = false)
    private Long length;

    @Lob
    @Column(columnDefinition = "TEXT", nullable = false)
    private String sequence;

    @ManyToOne
    @JoinColumn(name = "genome_id")
    private Genome genome;

    public Chromosome() {}

    // Getters y setters...
    public Long getId() { return id; }
    public String getName() { return name; }
    public Long getLength() { return length; }
    public String getSequence() { return sequence; }
    public Genome getGenome() { return genome; }
    public void setId(Long id) { this.id = id; }
    public void setName(String name) { this.name = name; }
    public void setLength(Long length) { this.length = length; }
    public void setSequence(String sequence) { this.sequence = sequence; }
    public void setGenome(Genome genome) { this.genome = genome; }
}
