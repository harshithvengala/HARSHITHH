package com.viswakarma.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CostBreakdownDto {
    private BigDecimal materialCost;
    private BigDecimal laborCost;
    private BigDecimal totalCost;
}
