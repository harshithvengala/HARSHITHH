package com.viswakarma.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class MaterialRequirementDto {
    private String materialName;
    private BigDecimal quantity;
    private String unit;
    private BigDecimal cost;
    private String phase;
}
