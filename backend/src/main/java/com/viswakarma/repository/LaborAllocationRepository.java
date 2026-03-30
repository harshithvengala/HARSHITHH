package com.viswakarma.repository;

import com.viswakarma.model.LaborAllocation;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.UUID;
import java.util.List;

@Repository
public interface LaborAllocationRepository extends JpaRepository<LaborAllocation, UUID> {
    List<LaborAllocation> findByPhaseId(UUID phaseId);
}
