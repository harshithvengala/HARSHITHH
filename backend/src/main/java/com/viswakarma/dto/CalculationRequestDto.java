package com.viswakarma.dto;

import lombok.Data;

@Data
public class CalculationRequestDto {
    private ProjectInputsDto inputs;
    private ProjectConfigDto config;
}
