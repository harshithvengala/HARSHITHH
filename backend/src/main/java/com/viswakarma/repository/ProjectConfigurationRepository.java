package com.viswakarma.repository;

import com.viswakarma.model.ProjectConfiguration;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.UUID;
import java.util.Optional;

@Repository
public interface ProjectConfigurationRepository extends JpaRepository<ProjectConfiguration, UUID> {
    Optional<ProjectConfiguration> findByProjectId(UUID projectId);
}
