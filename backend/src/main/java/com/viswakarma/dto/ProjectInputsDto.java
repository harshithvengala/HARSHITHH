package com.viswakarma.dto;

import lombok.Data;

import java.math.BigDecimal;

@Data
public class ProjectInputsDto {
    private BigDecimal builtUpArea;
    private Integer numberOfFloors;
    private Integer projectTimeline;
}
