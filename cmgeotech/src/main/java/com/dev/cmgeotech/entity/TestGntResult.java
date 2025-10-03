package com.dev.cmgeotech.entity;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "tests_gnt_results",
        uniqueConstraints = @UniqueConstraint(name = "uq_gnt_results_test_sieve",
                columnNames = {"test_id", "sieve_id"}))
public class TestGntResult {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "test_result_id")
    private Long id;

    @ManyToOne @JoinColumn(name = "test_id", nullable = false)
    private TestGnt test;

    @ManyToOne @JoinColumn(name = "sieve_id", nullable = false)
    private Sieve sieve;

    @Column(name = "mass_retained_g", precision = 10, scale = 3)
    private BigDecimal massRetainedG;

    @Column(name = "cum_mass_retained_g", precision = 10, scale = 3)
    private BigDecimal cumMassRetainedG;

    @Column(name = "percent_retained", precision = 6, scale = 3)
    private BigDecimal percentRetained;

    @Column(name = "percent_passing", precision = 6, scale = 3)
    private BigDecimal percentPassing;

    @Column(name = "created_at")
    private LocalDateTime createdAt;

    @Column(name = "updated_at")
    private LocalDateTime updatedAt;

    // getters/setters...
    public Long getId() { return id; }
    public TestGnt getTest() { return test; }
    public void setTest(TestGnt test) { this.test = test; }
    public Sieve getSieve() { return sieve; }
    public void setSieve(Sieve sieve) { this.sieve = sieve; }
    public BigDecimal getMassRetainedG() { return massRetainedG; }
    public void setMassRetainedG(BigDecimal massRetainedG) { this.massRetainedG = massRetainedG; }
    public BigDecimal getCumMassRetainedG() { return cumMassRetainedG; }
    public void setCumMassRetainedG(BigDecimal cumMassRetainedG) { this.cumMassRetainedG = cumMassRetainedG; }
    public BigDecimal getPercentRetained() { return percentRetained; }
    public void setPercentRetained(BigDecimal percentRetained) { this.percentRetained = percentRetained; }
    public BigDecimal getPercentPassing() { return percentPassing; }
    public void setPercentPassing(BigDecimal percentPassing) { this.percentPassing = percentPassing; }
    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }
    public LocalDateTime getUpdatedAt() { return updatedAt; }
    public void setUpdatedAt(LocalDateTime updatedAt) { this.updatedAt = updatedAt; }
}
