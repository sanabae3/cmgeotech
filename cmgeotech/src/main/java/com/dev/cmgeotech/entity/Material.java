package com.dev.cmgeotech.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "materials")
public class Material {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "material_id")
    private Long id;

    @Column(name = "material_code", unique = true, length = 50)
    private String materialCode;

    @Column(name = "material_name", length = 255)
    private String materialName;

    @Column(columnDefinition = "TEXT")
    private String description;

    // getters/setters
    public Long getId() { return id; }
    public String getMaterialCode() { return materialCode; }
    public void setMaterialCode(String materialCode) { this.materialCode = materialCode; }
    public String getMaterialName() { return materialName; }
    public void setMaterialName(String materialName) { this.materialName = materialName; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
}
