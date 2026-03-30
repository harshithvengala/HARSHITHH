package com.viswakarma.model;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.CreationTimestamp;
import java.time.OffsetDateTime;
import java.util.UUID;

@Entity
@Table(name = "weekly_schedules")
@Data
@NoArgsConstructor
public class WeeklySchedule {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "project_id", nullable = false)
    private Project project;

    @Column(name = "week_number", nullable = false)
    private Integer weekNumber;

    @Column(name = "phase_name", nullable = false)
    private String phaseName;

    // In a real app we might use hibernate-types for JSONB mapping
    // We will define it as byte[] or String for simplified initial mapping,
    // or use hypersistence-utils
    // For now we map it as String containing JSON text

    @Column(name = "tasks", columnDefinition = "TEXT")
    private String tasks = "[]";

    @Column(name = "workforce_required", columnDefinition = "TEXT")
    private String workforceRequired = "{}";

    @Column(name = "materials_needed", columnDefinition = "TEXT")
    private String materialsNeeded = "{}";

    @CreationTimestamp
    @Column(name = "created_at", updatable = false)
    private OffsetDateTime createdAt;
}
