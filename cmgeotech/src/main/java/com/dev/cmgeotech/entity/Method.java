package com.dev.cmgeotech.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "methods")
public class Method {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "method_id")
    private Long id;

    @Column(name = "method_code", unique = true, length = 50)
    private String methodCode;

    @Column(length = 255)
    private String description;

    // getters/setters
    public Long getId() { return id; }
    public String getMethodCode() { return methodCode; }
    public void setMethodCode(String methodCode) { this.methodCode = methodCode; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
}
