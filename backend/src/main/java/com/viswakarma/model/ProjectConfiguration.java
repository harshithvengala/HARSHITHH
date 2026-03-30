package com.viswakarma.model;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.math.BigDecimal;
import java.time.OffsetDateTime;
import java.util.UUID;

@Entity
@Table(name = "project_configurations")
@Data
@NoArgsConstructor
public class ProjectConfiguration {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "project_id", nullable = false)
    private Project project;

    @Column(name = "mason_wage")
    private BigDecimal masonWage = new BigDecimal("800");

    @Column(name = "labor_wage")
    private BigDecimal laborWage = new BigDecimal("600");

    @Column(name = "electrician_wage")
    private BigDecimal electricianWage = new BigDecimal("1000");

    @Column(name = "plumber_wage")
    private BigDecimal plumberWage = new BigDecimal("1000");

    @Column(name = "cement_rate")
    private BigDecimal cementRate = new BigDecimal("400");

    @Column(name = "steel_rate")
    private BigDecimal steelRate = new BigDecimal("60");

    @Column(name = "sand_rate")
    private BigDecimal sandRate = new BigDecimal("1500");

    @Column(name = "aggregate_rate")
    private BigDecimal aggregateRate = new BigDecimal("1800");

    @Column(name = "brick_rate")
    private BigDecimal brickRate = new BigDecimal("6000");

    @CreationTimestamp
    @Column(name = "created_at", updatable = false)
    private OffsetDateTime createdAt;

    @UpdateTimestamp
    @Column(name = "updated_at")
    private OffsetDateTime updatedAt;
}
