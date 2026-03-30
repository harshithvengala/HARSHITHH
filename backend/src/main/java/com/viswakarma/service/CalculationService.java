package com.viswakarma.service;

import com.viswakarma.dto.*;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class CalculationService {

    public ProjectCalculationResultDto calculateProjectDetails(ProjectInputsDto inputs, ProjectConfigDto config) {
        ProjectCalculationResultDto result = new ProjectCalculationResultDto();

        List<MaterialRequirementDto> materials = calculateMaterialRequirements(inputs, config);
        List<PhaseDataDto> phases = calculatePhases(inputs, config);
        CostBreakdownDto costData = calculateCostBreakdown(materials, phases);
        List<WeeklyScheduleDto> schedule = generateWeeklySchedule(phases, materials);
        List<LayoutSuggestionDto> layouts = generateLayoutSuggestions(inputs);

        result.setMaterials(materials);
        result.setPhases(phases);
        result.setCostBreakdown(costData);
        result.setSchedule(schedule);
        result.setLayoutSuggestions(layouts);

        return result;
    }

    private List<MaterialRequirementDto> calculateMaterialRequirements(ProjectInputsDto inputs, ProjectConfigDto config) {
        BigDecimal totalArea = inputs.getBuiltUpArea().multiply(BigDecimal.valueOf(inputs.getNumberOfFloors()));

        long cementBags = (long) Math.ceil(totalArea.doubleValue() * 0.4);
        long steelKg = (long) Math.ceil(totalArea.doubleValue() * 4);
        long sandCubicMeters = (long) Math.ceil(totalArea.doubleValue() * 0.05);
        long aggregateCubicMeters = (long) Math.ceil(totalArea.doubleValue() * 0.06);
        long bricks = (long) Math.ceil(totalArea.doubleValue() * 8);

        List<MaterialRequirementDto> list = new ArrayList<>();
        
        list.add(new MaterialRequirementDto("Cement", BigDecimal.valueOf(cementBags), "bags", config.getCementRate().multiply(BigDecimal.valueOf(cementBags)), "Foundation & Structure"));
        list.add(new MaterialRequirementDto("Steel", BigDecimal.valueOf(steelKg), "kg", config.getSteelRate().multiply(BigDecimal.valueOf(steelKg)), "Structure"));
        list.add(new MaterialRequirementDto("Sand", BigDecimal.valueOf(sandCubicMeters), "m³", config.getSandRate().multiply(BigDecimal.valueOf(sandCubicMeters)), "Foundation & Structure"));
        list.add(new MaterialRequirementDto("Aggregate", BigDecimal.valueOf(aggregateCubicMeters), "m³", config.getAggregateRate().multiply(BigDecimal.valueOf(aggregateCubicMeters)), "Foundation & Structure"));
        list.add(new MaterialRequirementDto("Bricks", BigDecimal.valueOf(bricks), "units", config.getBrickRate().multiply(BigDecimal.valueOf(bricks / 1000.0)), "Structure & Finishing"));

        return list;
    }

    private List<PhaseDataDto> calculatePhases(ProjectInputsDto inputs, ProjectConfigDto config) {
        BigDecimal totalArea = inputs.getBuiltUpArea().multiply(BigDecimal.valueOf(inputs.getNumberOfFloors()));
        int projectTimeline = inputs.getProjectTimeline();

        int foundationWeeks = (int) Math.ceil(projectTimeline * 0.25);
        int structureWeeks = (int) Math.ceil(projectTimeline * 0.35);
        int roofingWeeks = (int) Math.ceil(projectTimeline * 0.15);
        int finishingWeeks = projectTimeline - foundationWeeks - structureWeeks - roofingWeeks;

        List<PhaseDataDto> phases = new ArrayList<>();

        // Foundation Phase
        PhaseDataDto fPhase = new PhaseDataDto();
        fPhase.setPhaseName("Foundation");
        fPhase.setPhaseOrder(1);
        fPhase.setStartWeek(1);
        fPhase.setDurationWeeks(foundationWeeks);
        fPhase.getLaborAllocations().add(new LaborAllocationDto("Mason", (int) Math.ceil(totalArea.doubleValue() / 500), foundationWeeks * 6, config.getMasonWage().multiply(BigDecimal.valueOf(Math.ceil(totalArea.doubleValue() / 500) * foundationWeeks * 6))));
        fPhase.getLaborAllocations().add(new LaborAllocationDto("Labor", (int) Math.ceil(totalArea.doubleValue() / 300), foundationWeeks * 6, config.getLaborWage().multiply(BigDecimal.valueOf(Math.ceil(totalArea.doubleValue() / 300) * foundationWeeks * 6))));
        phases.add(fPhase);

        // Structure Phase
        PhaseDataDto sPhase = new PhaseDataDto();
        sPhase.setPhaseName("Structure");
        sPhase.setPhaseOrder(2);
        sPhase.setStartWeek(foundationWeeks + 1);
        sPhase.setDurationWeeks(structureWeeks);
        sPhase.getLaborAllocations().add(new LaborAllocationDto("Mason", (int) Math.ceil(totalArea.doubleValue() / 400), structureWeeks * 6, config.getMasonWage().multiply(BigDecimal.valueOf(Math.ceil(totalArea.doubleValue() / 400) * structureWeeks * 6))));
        sPhase.getLaborAllocations().add(new LaborAllocationDto("Labor", (int) Math.ceil(totalArea.doubleValue() / 250), structureWeeks * 6, config.getLaborWage().multiply(BigDecimal.valueOf(Math.ceil(totalArea.doubleValue() / 250) * structureWeeks * 6))));
        phases.add(sPhase);

        // Roofing Phase
        PhaseDataDto rPhase = new PhaseDataDto();
        rPhase.setPhaseName("Roofing");
        rPhase.setPhaseOrder(3);
        rPhase.setStartWeek(foundationWeeks + structureWeeks + 1);
        rPhase.setDurationWeeks(roofingWeeks);
        rPhase.getLaborAllocations().add(new LaborAllocationDto("Mason", (int) Math.ceil(totalArea.doubleValue() / 600), roofingWeeks * 6, config.getMasonWage().multiply(BigDecimal.valueOf(Math.ceil(totalArea.doubleValue() / 600) * roofingWeeks * 6))));
        rPhase.getLaborAllocations().add(new LaborAllocationDto("Labor", (int) Math.ceil(totalArea.doubleValue() / 400), roofingWeeks * 6, config.getLaborWage().multiply(BigDecimal.valueOf(Math.ceil(totalArea.doubleValue() / 400) * roofingWeeks * 6))));
        phases.add(rPhase);

        // Finishing Phase
        PhaseDataDto finPhase = new PhaseDataDto();
        finPhase.setPhaseName("Finishing");
        finPhase.setPhaseOrder(4);
        finPhase.setStartWeek(foundationWeeks + structureWeeks + roofingWeeks + 1);
        finPhase.setDurationWeeks(finishingWeeks);
        finPhase.getLaborAllocations().add(new LaborAllocationDto("Mason", (int) Math.ceil(totalArea.doubleValue() / 500), finishingWeeks * 6, config.getMasonWage().multiply(BigDecimal.valueOf(Math.ceil(totalArea.doubleValue() / 500) * finishingWeeks * 6))));
        finPhase.getLaborAllocations().add(new LaborAllocationDto("Electrician", (int) Math.ceil(totalArea.doubleValue() / 800), finishingWeeks * 6, config.getElectricianWage().multiply(BigDecimal.valueOf(Math.ceil(totalArea.doubleValue() / 800) * finishingWeeks * 6))));
        finPhase.getLaborAllocations().add(new LaborAllocationDto("Plumber", (int) Math.ceil(totalArea.doubleValue() / 800), finishingWeeks * 6, config.getPlumberWage().multiply(BigDecimal.valueOf(Math.ceil(totalArea.doubleValue() / 800) * finishingWeeks * 6))));
        finPhase.getLaborAllocations().add(new LaborAllocationDto("Labor", (int) Math.ceil(totalArea.doubleValue() / 350), finishingWeeks * 6, config.getLaborWage().multiply(BigDecimal.valueOf(Math.ceil(totalArea.doubleValue() / 350) * finishingWeeks * 6))));
        phases.add(finPhase);

        for (PhaseDataDto phase : phases) {
            BigDecimal costEst = BigDecimal.ZERO;
            for (LaborAllocationDto labor : phase.getLaborAllocations()) {
                costEst = costEst.add(labor.getCost());
            }
            phase.setCostEstimate(costEst);
        }

        return phases;
    }

    private CostBreakdownDto calculateCostBreakdown(List<MaterialRequirementDto> materials, List<PhaseDataDto> phases) {
        BigDecimal materialCost = BigDecimal.ZERO;
        for (MaterialRequirementDto mod : materials) {
            materialCost = materialCost.add(mod.getCost());
        }

        BigDecimal laborCost = BigDecimal.ZERO;
        for (PhaseDataDto phase : phases) {
            for (LaborAllocationDto lab : phase.getLaborAllocations()) {
                laborCost = laborCost.add(lab.getCost());
            }
        }

        return new CostBreakdownDto(materialCost, laborCost, materialCost.add(laborCost));
    }

    private List<WeeklyScheduleDto> generateWeeklySchedule(List<PhaseDataDto> phases, List<MaterialRequirementDto> materials) {
        List<WeeklyScheduleDto> schedule = new ArrayList<>();

        for (PhaseDataDto phase : phases) {
            for (int week = 0; week < phase.getDurationWeeks(); week++) {
                int weekNumber = phase.getStartWeek() + week;
                boolean isFirstWeek = (week == 0);
                boolean isLastWeek = (week == phase.getDurationWeeks() - 1);

                List<String> tasks = generateTasksForWeek(phase.getPhaseName(), week, isFirstWeek, isLastWeek);

                Map<String, Integer> workforceRequired = new HashMap<>();
                for (LaborAllocationDto labor : phase.getLaborAllocations()) {
                    workforceRequired.put(labor.getWorkerType(), labor.getQuantity());
                }

                Map<String, Integer> materialsNeeded = new HashMap<>();
                for (MaterialRequirementDto material : materials) {
                    if (material.getPhase().contains(phase.getPhaseName())) {
                        double weeklyQty = material.getQuantity().doubleValue() / phase.getDurationWeeks();
                        materialsNeeded.put(material.getMaterialName(), (int) Math.ceil(weeklyQty));
                    }
                }

                WeeklyScheduleDto ws = new WeeklyScheduleDto();
                ws.setWeekNumber(weekNumber);
                ws.setPhaseName(phase.getPhaseName());
                ws.setTasks(tasks);
                ws.setWorkforceRequired(workforceRequired);
                ws.setMaterialsNeeded(materialsNeeded);
                schedule.add(ws);
            }
        }

        return schedule;
    }

    private List<String> generateTasksForWeek(String phaseName, int weekIndex, boolean isFirstWeek, boolean isLastWeek) {
        Map<String, List<List<String>>> taskMap = new HashMap<>();
        taskMap.put("Foundation", List.of(
                List.of("Site preparation and marking", "Excavation work begins", "Soil testing"),
                List.of("Deep excavation", "Foundation layout marking", "Reinforcement preparation"),
                List.of("Foundation concrete pouring", "Curing process", "Foundation leveling"),
                List.of("Foundation waterproofing", "Backfilling", "Quality inspection")
        ));
        taskMap.put("Structure", List.of(
                List.of("Column reinforcement", "Formwork preparation", "First floor slab preparation"),
                List.of("Beam and slab reinforcement", "Concrete pouring", "Curing"),
                List.of("Second floor construction", "Column extension", "Wall construction"),
                List.of("Structural completion", "Load testing", "Quality checks")
        ));
        taskMap.put("Roofing", List.of(
                List.of("Roof slab preparation", "Waterproofing layer", "Insulation work"),
                List.of("Roof finishing", "Drainage system", "Parapet construction"),
                List.of("Final waterproofing", "Roof testing", "Completion checks")
        ));
        taskMap.put("Finishing", List.of(
                List.of("Electrical conduit installation", "Plumbing rough-in", "Window and door frames"),
                List.of("Plastering work", "Flooring preparation", "Electrical wiring"),
                List.of("Painting and finishing", "Fixture installation", "Final touches"),
                List.of("Quality inspection", "Cleaning", "Handover preparation")
        ));

        List<List<String>> phaseTasks = taskMap.getOrDefault(phaseName, List.of(List.of("Work in progress")));
        int taskIndex = Math.min(weekIndex, phaseTasks.size() - 1);
        return phaseTasks.get(taskIndex);
    }

    private List<LayoutSuggestionDto> generateLayoutSuggestions(ProjectInputsDto inputs) {
        List<LayoutSuggestionDto> suggestions = new ArrayList<>();
        double builtUpArea = inputs.getBuiltUpArea().doubleValue();
        int numberOfFloors = inputs.getNumberOfFloors();

        for (int floor = 1; floor <= numberOfFloors; floor++) {
            boolean isGroundFloor = (floor == 1);
            boolean isTopFloor = (floor == numberOfFloors);

            int bedrooms = 0, bathrooms = 0, kitchen = 0, livingRoom = 0, diningRoom = 0, balconies = 0, utilities = 0;

            if (builtUpArea < 800) {
                bedrooms = 2; bathrooms = 1; kitchen = 1; livingRoom = 1; diningRoom = 0;
                balconies = isGroundFloor ? 0 : 1;
                utilities = 1;
            } else if (builtUpArea < 1500) {
                bedrooms = 3; bathrooms = 2; kitchen = 1; livingRoom = 1; diningRoom = 1;
                balconies = isGroundFloor ? 0 : 1;
                utilities = 1;
            } else if (builtUpArea < 2500) {
                bedrooms = 4; bathrooms = 3; kitchen = 1; livingRoom = 1; diningRoom = 1;
                balconies = 2; utilities = 1;
            } else {
                bedrooms = 5; bathrooms = 4; kitchen = 1; livingRoom = 2; diningRoom = 1;
                balconies = 2; utilities = 2;
            }

            int totalRooms = bedrooms + bathrooms + kitchen + livingRoom + diningRoom + balconies + utilities;

            String suggestionText = "";
            if (isGroundFloor) {
                suggestionText = "Ground floor optimized for common areas. Consider placing living room, dining room, and kitchen with easy access. Include a guest bedroom if space permits. Ensure proper ventilation and natural lighting.";
            } else if (isTopFloor) {
                suggestionText = "Top floor ideal for private spaces. Position bedrooms to maximize privacy and natural light. Consider a terrace or extended balcony space. Master bedroom can have attached bathroom and balcony access.";
            } else {
                suggestionText = "Mid-floor layout balanced for bedrooms and family spaces. Optimize room placement for cross-ventilation. Consider positioning bathrooms centrally to reduce plumbing costs.";
            }

            LayoutSuggestionDto.LayoutConfigDto lc = new LayoutSuggestionDto.LayoutConfigDto();
            lc.setBedrooms(bedrooms); lc.setBathrooms(bathrooms); lc.setKitchen(kitchen);
            lc.setLivingRoom(livingRoom); lc.setDiningRoom(diningRoom); lc.setBalconies(balconies); lc.setUtilities(utilities);

            LayoutSuggestionDto ls = new LayoutSuggestionDto();
            ls.setFloorNumber(floor);
            ls.setTotalRooms(totalRooms);
            ls.setLayoutConfig(lc);
            ls.setSuggestions(suggestionText);
            suggestions.add(ls);
        }

        return suggestions;
    }
}
