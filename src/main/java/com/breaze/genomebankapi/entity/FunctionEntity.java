package com.breaze.genomebankapi.entity;

import jakarta.persistence.*;

/**
 * Entidad FunctionEntity: código, nombre descriptivo y categoría (BP/MF/CC).
 */
@Entity
@Table(name = "functions")
public class FunctionEntity {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true, nullable = false)
    private String code;

    @Column(nullable = false)
    private String name;

    @Column(nullable = false)
    private String category;

    public FunctionEntity() {}

    // Getters y setters...
    public Long getId() { return id; }
    public String getCode() { return code; }
    public String getName() { return name; }
    public String getCategory() { return category; }
    public void setId(Long id) { this.id = id; }
    public void setCode(String code) { this.code = code; }
    public void setName(String name) { this.name = name; }
    public void setCategory(String category) { this.category = category; }
}
