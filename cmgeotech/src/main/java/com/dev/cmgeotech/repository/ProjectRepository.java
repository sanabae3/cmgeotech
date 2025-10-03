package com.dev.cmgeotech.repository;

import com.dev.cmgeotech.entity.Project;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface ProjectRepository extends JpaRepository<Project, Long> {
    Optional<Project> findByProjectCode(String projectCode);
    List<Project> findByClientNameContainingIgnoreCase(String clientName);
    List<Project> findByProjectNameContainingIgnoreCase(String projectName);
}
