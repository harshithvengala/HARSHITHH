package com.viswakarma.controller;

import com.viswakarma.dto.CalculationRequestDto;
import com.viswakarma.dto.ProjectCalculationResultDto;
import com.viswakarma.service.CalculationService;
import com.viswakarma.model.Project;
import com.viswakarma.service.ProjectService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/projects")
@CrossOrigin(origins = "*")
public class ProjectController {

    private final ProjectService projectService;
    private final CalculationService calculationService;

    public ProjectController(ProjectService projectService, CalculationService calculationService) {
        this.projectService = projectService;
        this.calculationService = calculationService;
    }

    @PostMapping("/calculate")
    public ResponseEntity<ProjectCalculationResultDto> calculate(@RequestBody CalculationRequestDto request) {
        // Return calculation result immediately to the frontend
        ProjectCalculationResultDto result = calculationService.calculateProjectDetails(request.getInputs(), request.getConfig());
        
        // Asynchronously save the project (or just save it synchronously for simplicity for now)
        projectService.saveProject(request);
        
        return ResponseEntity.ok(result);
    }

    @GetMapping
    public ResponseEntity<List<Project>> getAllProjects() {
        return ResponseEntity.ok(projectService.getAllProjects());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Project> getProjectById(@PathVariable UUID id) {
        try {
            return ResponseEntity.ok(projectService.getProjectById(id));
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteProject(@PathVariable UUID id) {
        projectService.deleteProject(id);
        return ResponseEntity.noContent().build();
    }
}
