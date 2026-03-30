package com.viswakarma.model;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.CreationTimestamp;

import java.time.OffsetDateTime;
import java.util.UUID;

@Entity
@Table(name = "layout_suggestions")
@Data
@NoArgsConstructor
public class LayoutSuggestion {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "project_id", nullable = false)
    private Project project;

    @Column(name = "floor_number", nullable = false)
    private Integer floorNumber;

    @Column(name = "layout_config", columnDefinition = "TEXT")
    private String layoutConfig = "{}";

    @Column(name = "total_rooms")
    private Integer totalRooms = 0;

    @Column(name = "suggestions")
    private String suggestions = "";

    @CreationTimestamp
    @Column(name = "created_at", updatable = false)
    private OffsetDateTime createdAt;
}
