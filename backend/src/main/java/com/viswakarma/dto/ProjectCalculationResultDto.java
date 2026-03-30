package com.viswakarma.dto;

import lombok.Data;

import java.util.List;

@Data
public class ProjectCalculationResultDto {
    private List<MaterialRequirementDto> materials;
    private List<PhaseDataDto> phases;
    private CostBreakdownDto costBreakdown;
    private List<WeeklyScheduleDto> schedule;
    private List<LayoutSuggestionDto> layoutSuggestions;
}
