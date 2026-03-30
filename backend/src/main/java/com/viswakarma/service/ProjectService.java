package com.viswakarma.service;

import com.viswakarma.dto.*;
import com.viswakarma.model.*;
import com.viswakarma.repository.*;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class ProjectService {

    private final ProjectRepository projectRepository;
    private final CalculationService calculationService;
    private final ObjectMapper objectMapper;

    public ProjectService(ProjectRepository projectRepository, 
                          CalculationService calculationService,
                          ObjectMapper objectMapper) {
        this.projectRepository = projectRepository;
        this.calculationService = calculationService;
        this.objectMapper = objectMapper;
    }

    @Transactional
    public Project saveProject(CalculationRequestDto request) {
        // 1. Calculate the project details
        ProjectCalculationResultDto resultDto = calculationService.calculateProjectDetails(request.getInputs(), request.getConfig());

        // 2. Map to Entities
        Project project = new Project();
        project.setUserId(UUID.randomUUID()); // Mock user ID for now
        project.setProjectName("New Construction Project");
        project.setBuiltUpArea(request.getInputs().getBuiltUpArea());
        project.setNumberOfFloors(request.getInputs().getNumberOfFloors());
        project.setProjectTimeline(request.getInputs().getProjectTimeline());
        project.setTotalCost(resultDto.getCostBreakdown().getTotalCost());
        project.setStatus("draft");

        // 3. Map Configuration
        ProjectConfiguration config = new ProjectConfiguration();
        config.setProject(project);
        config.setMasonWage(request.getConfig().getMasonWage());
        config.setLaborWage(request.getConfig().getLaborWage());
        config.setElectricianWage(request.getConfig().getElectricianWage());
        config.setPlumberWage(request.getConfig().getPlumberWage());
        config.setCementRate(request.getConfig().getCementRate());
        config.setSteelRate(request.getConfig().getSteelRate());
        config.setSandRate(request.getConfig().getSandRate());
        config.setAggregateRate(request.getConfig().getAggregateRate());
        config.setBrickRate(request.getConfig().getBrickRate());
        project.setConfiguration(config);

        // 4. Map Phases and Labor Allocations
        List<ProjectPhase> phases = resultDto.getPhases().stream().map(pDto -> {
            ProjectPhase phase = new ProjectPhase();
            phase.setProject(project);
            phase.setPhaseName(pDto.getPhaseName());
            phase.setPhaseOrder(pDto.getPhaseOrder());
            phase.setStartWeek(pDto.getStartWeek());
            phase.setDurationWeeks(pDto.getDurationWeeks());
            phase.setCostEstimate(pDto.getCostEstimate());
            
            List<LaborAllocation> labors = pDto.getLaborAllocations().stream().map(lDto -> {
                LaborAllocation labor = new LaborAllocation();
                labor.setPhase(phase);
                labor.setWorkerType(lDto.getWorkerType());
                labor.setQuantity(lDto.getQuantity());
                labor.setDaysRequired(lDto.getDaysRequired());
                return labor;
            }).collect(Collectors.toList());
            
            phase.setLaborAllocations(labors);
            return phase;
        }).collect(Collectors.toList());
        project.setPhases(phases);

        // 5. Map Material Requirements
        List<MaterialRequirement> materials = resultDto.getMaterials().stream().map(mDto -> {
            MaterialRequirement mat = new MaterialRequirement();
            mat.setProject(project);
            mat.setMaterialName(mDto.getMaterialName());
            mat.setQuantity(mDto.getQuantity());
            mat.setUnit(mDto.getUnit());
            mat.setCost(mDto.getCost());
            mat.setPhase(mDto.getPhase());
            return mat;
        }).collect(Collectors.toList());
        project.setMaterialRequirements(materials);

        // 6. Map Weekly Schedule (JSON serialization)
        List<WeeklySchedule> schedules = resultDto.getSchedule().stream().map(sDto -> {
            WeeklySchedule ws = new WeeklySchedule();
            ws.setProject(project);
            ws.setWeekNumber(sDto.getWeekNumber());
            ws.setPhaseName(sDto.getPhaseName());
            try {
                ws.setTasks(objectMapper.writeValueAsString(sDto.getTasks()));
                ws.setWorkforceRequired(objectMapper.writeValueAsString(sDto.getWorkforceRequired()));
                ws.setMaterialsNeeded(objectMapper.writeValueAsString(sDto.getMaterialsNeeded()));
            } catch (Exception e) {
                ws.setTasks("[]");
            }
            return ws;
        }).collect(Collectors.toList());
        project.setWeeklySchedules(schedules);

        // 7. Map Layout Suggestions
        List<LayoutSuggestion> layouts = resultDto.getLayoutSuggestions().stream().map(lDto -> {
            LayoutSuggestion ls = new LayoutSuggestion();
            ls.setProject(project);
            ls.setFloorNumber(lDto.getFloorNumber());
            ls.setTotalRooms(lDto.getTotalRooms());
            ls.setSuggestions(lDto.getSuggestions());
            try {
                ls.setLayoutConfig(objectMapper.writeValueAsString(lDto.getLayoutConfig()));
            } catch (Exception e) {
                ls.setLayoutConfig("{}");
            }
            return ls;
        }).collect(Collectors.toList());
        project.setLayoutSuggestions(layouts);

        return projectRepository.save(project);
    }

    public List<Project> getAllProjects() {
        return projectRepository.findAll();
    }

    public Project getProjectById(UUID id) {
        return projectRepository.findById(id).orElseThrow(() -> new RuntimeException("Project not found"));
    }

    @Transactional
    public void deleteProject(UUID id) {
        projectRepository.deleteById(id);
    }
}
