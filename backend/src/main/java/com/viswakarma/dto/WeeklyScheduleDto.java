package com.viswakarma.dto;

import lombok.Data;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Data
public class WeeklyScheduleDto {
    private Integer weekNumber;
    private String phaseName;
    private List<String> tasks = new ArrayList<>();
    private Map<String, Integer> workforceRequired = new HashMap<>();
    private Map<String, Integer> materialsNeeded = new HashMap<>();
}
