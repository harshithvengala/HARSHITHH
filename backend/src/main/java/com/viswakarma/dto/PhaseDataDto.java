package com.viswakarma.dto;

import lombok.Data;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

@Data
public class PhaseDataDto {
    private String phaseName;
    private Integer phaseOrder;
    private Integer startWeek;
    private Integer durationWeeks;
    private BigDecimal costEstimate = BigDecimal.ZERO;
    private List<LaborAllocationDto> laborAllocations = new ArrayList<>();
}
