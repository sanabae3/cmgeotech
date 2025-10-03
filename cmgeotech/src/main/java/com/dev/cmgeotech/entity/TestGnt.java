package com.dev.cmgeotech.entity;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "tests_gnt")
public class TestGnt {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "test_id")
    private Long id;

    @ManyToOne @JoinColumn(name = "sample_id", nullable = false)
    private Sample sample;

    @ManyToOne @JoinColumn(name = "method_id")
    private Method method;

    @ManyToOne @JoinColumn(name = "technician_id")
    private Technician technician;

    @Column(name = "test_code", unique = true, length = 100)
    private String testCode;

    @Column(name = "test_date")
    private LocalDate testDate;

    @Column(name = "oven_dry_mass_g", precision = 10, scale = 3)
    private BigDecimal ovenDryMassG;

    @Column(name = "tare_mass_g", precision = 10, scale = 3)
    private BigDecimal tareMassG;

    @Column(name = "total_mass_g", precision = 10, scale = 3)
    private BigDecimal totalMassG;

    @Enumerated(EnumType.STRING)
    @Column(name = "entry_mode", nullable = false, length = 11)
    private EntryMode entryMode = EntryMode.CUMULATIVE;

    @Column(columnDefinition = "TEXT")
    private String remarks;

    @Column(name = "created_at")
    private LocalDateTime createdAt;

    @Column(name = "updated_at")
    private LocalDateTime updatedAt;

    // getters/setters...
    public Long getId() { return id; }
    public Sample getSample() { return sample; }
    public void setSample(Sample sample) { this.sample = sample; }
    public Method getMethod() { return method; }
    public void setMethod(Method method) { this.method = method; }
    public Technician getTechnician() { return technician; }
    public void setTechnician(Technician technician) { this.technician = technician; }
    public String getTestCode() { return testCode; }
    public void setTestCode(String testCode) { this.testCode = testCode; }
    public LocalDate getTestDate() { return testDate; }
    public void setTestDate(LocalDate testDate) { this.testDate = testDate; }
    public BigDecimal getOvenDryMassG() { return ovenDryMassG; }
    public void setOvenDryMassG(BigDecimal ovenDryMassG) { this.ovenDryMassG = ovenDryMassG; }
    public BigDecimal getTareMassG() { return tareMassG; }
    public void setTareMassG(BigDecimal tareMassG) { this.tareMassG = tareMassG; }
    public BigDecimal getTotalMassG() { return totalMassG; }
    public void setTotalMassG(BigDecimal totalMassG) { this.totalMassG = totalMassG; }
    public EntryMode getEntryMode() { return entryMode; }
    public void setEntryMode(EntryMode entryMode) { this.entryMode = entryMode; }
    public String getRemarks() { return remarks; }
    public void setRemarks(String remarks) { this.remarks = remarks; }
    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }
    public LocalDateTime getUpdatedAt() { return updatedAt; }
    public void setUpdatedAt(LocalDateTime updatedAt) { this.updatedAt = updatedAt; }
}
