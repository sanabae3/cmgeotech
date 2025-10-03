package com.dev.cmgeotech.entity;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "tests_gnt_summary")
public class TestGntSummary {
    @Id
    @Column(name = "test_id")
    private Long testId; // PK == FK to tests_gnt

    @OneToOne
    @MapsId
    @JoinColumn(name = "test_id")
    private TestGnt test;

    @Column(name = "d10_mm", precision = 8, scale = 3)
    private BigDecimal d10;

    @Column(name = "d30_mm", precision = 8, scale = 3)
    private BigDecimal d30;

    @Column(name = "d60_mm", precision = 8, scale = 3)
    private BigDecimal d60;

    @Column(name = "cu", precision = 8, scale = 3)
    private BigDecimal cu;

    @Column(name = "cc", precision = 8, scale = 3)
    private BigDecimal cc;

    @Column(name = "fines_percent", precision = 6, scale = 3)
    private BigDecimal finesPercent;

    @Column(name = "created_at")
    private LocalDateTime createdAt;

    @Column(name = "updated_at")
    private LocalDateTime updatedAt;

    // getters/setters...
    public Long getTestId() { return testId; }
    public TestGnt getTest() { return test; }
    public void setTest(TestGnt test) { this.test = test; }
    public BigDecimal getD10() { return d10; }
    public void setD10(BigDecimal d10) { this.d10 = d10; }
    public BigDecimal getD30() { return d30; }
    public void setD30(BigDecimal d30) { this.d30 = d30; }
    public BigDecimal getD60() { return d60; }
    public void setD60(BigDecimal d60) { this.d60 = d60; }
    public BigDecimal getCu() { return cu; }
    public void setCu(BigDecimal cu) { this.cu = cu; }
    public BigDecimal getCc() { return cc; }
    public void setCc(BigDecimal cc) { this.cc = cc; }
    public BigDecimal getFinesPercent() { return finesPercent; }
    public void setFinesPercent(BigDecimal finesPercent) { this.finesPercent = finesPercent; }
    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }
    public LocalDateTime getUpdatedAt() { return updatedAt; }
    public void setUpdatedAt(LocalDateTime updatedAt) { this.updatedAt = updatedAt; }
}
