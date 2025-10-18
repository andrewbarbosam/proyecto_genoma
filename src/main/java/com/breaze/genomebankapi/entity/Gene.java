package com.breaze.genomebankapi.entity;

import jakarta.persistence.*;

/**
 * Entidad Gene: símbolo, posiciones start/end, hebra y secuencia.
 */
@Entity
@Table(name = "genes")
public class Gene {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String symbol;

    @Column(name = "start_pos", nullable = false)
    private Long start;

    @Column(name = "end_pos", nullable = false)
    private Long end;

    @Column(nullable = false)
    private String strand; // + o -

    @Lob
    @Column(columnDefinition = "TEXT", nullable = false)
    private String sequence;

    @ManyToOne
    @JoinColumn(name = "chromosome_id")
    private Chromosome chromosome;

    public Gene() {}

    // Getters y setters...
    public Long getId() { return id; }
    public String getSymbol() { return symbol; }
    public Long getStart() { return start; }
    public Long getEnd() { return end; }
    public String getStrand() { return strand; }
    public String getSequence() { return sequence; }
    public Chromosome getChromosome() { return chromosome; }
    public void setId(Long id) { this.id = id; }
    public void setSymbol(String symbol) { this.symbol = symbol; }
    public void setStart(Long start) { this.start = start; }
    public void setEnd(Long end) { this.end = end; }
    public void setStrand(String strand) { this.strand = strand; }
    public void setSequence(String sequence) { this.sequence = sequence; }
    public void setChromosome(Chromosome chromosome) { this.chromosome = chromosome; }
}
