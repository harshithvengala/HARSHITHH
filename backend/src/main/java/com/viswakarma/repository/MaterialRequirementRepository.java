package com.viswakarma.repository;

import com.viswakarma.model.MaterialRequirement;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.UUID;
import java.util.List;

@Repository
public interface MaterialRequirementRepository extends JpaRepository<MaterialRequirement, UUID> {
    List<MaterialRequirement> findByProjectId(UUID projectId);
}
