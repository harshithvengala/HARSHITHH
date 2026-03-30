package com.viswakarma.repository;

import com.viswakarma.model.ProjectPhase;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.UUID;
import java.util.List;

@Repository
public interface ProjectPhaseRepository extends JpaRepository<ProjectPhase, UUID> {
    List<ProjectPhase> findByProjectId(UUID projectId);
}
