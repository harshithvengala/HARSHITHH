package com.viswakarma.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class LaborAllocationDto {
    private String workerType;
    private Integer quantity;
    private Integer daysRequired;
    private BigDecimal cost;
}
