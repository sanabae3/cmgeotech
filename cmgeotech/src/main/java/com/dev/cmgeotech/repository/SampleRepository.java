package com.dev.cmgeotech.repository;

import com.dev.cmgeotech.entity.Sample;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface SampleRepository extends JpaRepository<Sample, Long> {
    Optional<Sample> findBySampleCode(String sampleCode);

    // Handy filters if your entity has these FKs set up
    List<Sample> findByProject_Id(Long projectId);
    List<Sample> findByLocation_Id(Long locationId);
    List<Sample> findByMaterial_Id(Long materialId);
}
