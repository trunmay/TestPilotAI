package com.testpilotai.backend.project.service;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.testpilotai.backend.project.entity.Project;
import com.testpilotai.backend.project.repository.ProjectRepository;

@Service 
@Transactional(readOnly = true)
public class ProjectService {
    private final ProjectRepository projectRepository;

    public ProjectService(ProjectRepository projectRepository) {
        this.projectRepository = projectRepository;
    }

    @Transactional 
    public Project createProject(String name, String description){
        Project project = new Project(name, description);
        return projectRepository.save(project);
    

    }
    public Optional<Project> getProjectById(UUID projectId) {
        return projectRepository.findById(projectId);
    }

    public List<Project> getAllProjects(){
        return projectRepository.findAll();
    }
    
    
    
}
