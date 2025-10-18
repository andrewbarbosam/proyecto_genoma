package com.breaze.genomebankapi.entity;

import jakarta.persistence.*;

/**
 * Entidad intermedia entre Gene y FunctionEntity
 */
@Entity
@Table(name = "gene_function")
public class GeneFunction {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne @JoinColumn(name = "gene_id")
    private Gene gene;

    @ManyToOne @JoinColumn(name = "function_id")
    private FunctionEntity function;

    private String evidence;

    public GeneFunction() {}

    // Getters y setters...
    public Long getId() { return id; }
    public Gene getGene() { return gene; }
    public FunctionEntity getFunction() { return function; }
    public String getEvidence() { return evidence; }
    public void setId(Long id) { this.id = id; }
    public void setGene(Gene gene) { this.gene = gene; }
    public void setFunction(FunctionEntity function) { this.function = function; }
    public void setEvidence(String evidence) { this.evidence = evidence; }
}
