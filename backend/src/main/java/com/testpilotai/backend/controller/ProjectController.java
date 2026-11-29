package com.testpilotai.backend.controller;

import java.net.URI;
import java.util.List;
import java.util.UUID;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.testpilotai.backend.project.dto.CreateProjectRequest;
import com.testpilotai.backend.project.dto.ProjectResponse;
import com.testpilotai.backend.project.entity.Project;
import com.testpilotai.backend.project.exception.ProjectNotFoundException;
import com.testpilotai.backend.project.mapping.ProjectMapper;
import com.testpilotai.backend.project.service.ProjectService;

import jakarta.validation.Valid;

@RestController 
@RequestMapping ("/api/v1/projects")
public class ProjectController {

    private final ProjectService projectService;
    
    public ProjectController(ProjectService projectService) {
        this.projectService = projectService;
    }

    @PostMapping 
    public ResponseEntity<ProjectResponse> createProject(
        @Valid @RequestBody CreateProjectRequest request ){
        Project project = projectService.createProject(request.name(), request.description());
          ProjectResponse response = ProjectMapper.toResponse(project);
          URI location = URI.create("/api/v1/projects/"+ response.id());
          return ResponseEntity.created(location).body(response);
    }
     @GetMapping("/{id}")
    public ResponseEntity<ProjectResponse> getProjectById(
            @PathVariable("id") UUID id) {

        Project project = projectService.getProjectById(id)
                .orElseThrow(
                    () -> new ProjectNotFoundException(id)
                );

        return ResponseEntity.ok(
                ProjectMapper.toResponse(project)
        );
    }

    @GetMapping
    public ResponseEntity<List<ProjectResponse>> getAllProjects() {

        List<ProjectResponse> projects = projectService
                .getAllProjects()
                .stream()
                .map(ProjectMapper::toResponse)
                .toList();

        return ResponseEntity.ok(projects);
    }
}
