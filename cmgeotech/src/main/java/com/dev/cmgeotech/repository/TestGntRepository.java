package com.dev.cmgeotech.repository;

import com.dev.cmgeotech.entity.TestGnt;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface TestGntRepository extends JpaRepository<TestGnt, Long> {
    Optional<TestGnt> findByTestCode(String testCode);

    // typical lookups
    List<TestGnt> findBySample_Id(Long sampleId);
    List<TestGnt> findByTechnician_Id(Long technicianId);
    List<TestGnt> findByMethod_Id(Long methodId);
}
