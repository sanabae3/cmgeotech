package com.dev.cmgeotech.entity;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "samples")
public class Sample {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "sample_id")
    private Long id;

    @Column(name = "sample_code", unique = true, length = 100)
    private String sampleCode;

    @ManyToOne @JoinColumn(name = "project_id")
    private Project project;

    @ManyToOne @JoinColumn(name = "location_id")
    private Location location;

    @ManyToOne @JoinColumn(name = "material_id")
    private Material material;

    @Column(name = "sampling_date")
    private LocalDate samplingDate;

    @Column(name = "received_date")
    private LocalDate receivedDate;

    @Column(name = "moisture_content", precision = 6, scale = 3)
    private BigDecimal moistureContent;

    @Column(columnDefinition = "TEXT")
    private String remarks;

    @Column(name = "created_at")
    private LocalDateTime createdAt;

    @Column(name = "updated_at")
    private LocalDateTime updatedAt;

    // getters/setters...
    public Long getId() { return id; }
    public String getSampleCode() { return sampleCode; }
    public void setSampleCode(String sampleCode) { this.sampleCode = sampleCode; }
    public Project getProject() { return project; }
    public void setProject(Project project) { this.project = project; }
    public Location getLocation() { return location; }
    public void setLocation(Location location) { this.location = location; }
    public Material getMaterial() { return material; }
    public void setMaterial(Material material) { this.material = material; }
    public LocalDate getSamplingDate() { return samplingDate; }
    public void setSamplingDate(LocalDate samplingDate) { this.samplingDate = samplingDate; }
    public LocalDate getReceivedDate() { return receivedDate; }
    public void setReceivedDate(LocalDate receivedDate) { this.receivedDate = receivedDate; }
    public BigDecimal getMoistureContent() { return moistureContent; }
    public void setMoistureContent(BigDecimal moistureContent) { this.moistureContent = moistureContent; }
    public String getRemarks() { return remarks; }
    public void setRemarks(String remarks) { this.remarks = remarks; }
    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }
    public LocalDateTime getUpdatedAt() { return updatedAt; }
    public void setUpdatedAt(LocalDateTime updatedAt) { this.updatedAt = updatedAt; }
}
