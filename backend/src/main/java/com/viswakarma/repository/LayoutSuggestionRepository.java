package com.viswakarma.repository;

import com.viswakarma.model.LayoutSuggestion;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.UUID;
import java.util.List;

@Repository
public interface LayoutSuggestionRepository extends JpaRepository<LayoutSuggestion, UUID> {
    List<LayoutSuggestion> findByProjectId(UUID projectId);
}
