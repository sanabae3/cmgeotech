package com.dev.cmgeotech.entity;

import jakarta.persistence.*;
import java.math.BigDecimal;

@Entity
@Table(name = "sieves",
        uniqueConstraints = @UniqueConstraint(name = "uq_sieves_aperture_mesh",
                columnNames = {"aperture_mm", "mesh_designation"}))
public class Sieve {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "sieve_id")
    private Long id;

    @Column(name = "aperture_mm", precision = 8, scale = 3)
    private BigDecimal apertureMm;

    @Column(name = "mesh_designation", length = 50)
    private String meshDesignation;

    // getters/setters
    public Long getId() { return id; }
    public BigDecimal getApertureMm() { return apertureMm; }
    public void setApertureMm(BigDecimal apertureMm) { this.apertureMm = apertureMm; }
    public String getMeshDesignation() { return meshDesignation; }
    public void setMeshDesignation(String meshDesignation) { this.meshDesignation = meshDesignation; }
}
