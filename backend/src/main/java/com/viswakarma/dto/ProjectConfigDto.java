package com.viswakarma.dto;

import lombok.Data;

import java.math.BigDecimal;

@Data
public class ProjectConfigDto {
    private BigDecimal masonWage = new BigDecimal("800");
    private BigDecimal laborWage = new BigDecimal("600");
    private BigDecimal electricianWage = new BigDecimal("1000");
    private BigDecimal plumberWage = new BigDecimal("1000");
    private BigDecimal cementRate = new BigDecimal("400");
    private BigDecimal steelRate = new BigDecimal("60");
    private BigDecimal sandRate = new BigDecimal("1500");
    private BigDecimal aggregateRate = new BigDecimal("1800");
    private BigDecimal brickRate = new BigDecimal("6000");
}
