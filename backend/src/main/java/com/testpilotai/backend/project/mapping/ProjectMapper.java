package com.testpilotai.backend.project.mapping;

import com.testpilotai.backend.project.dto.ProjectResponse;
import com.testpilotai.backend.project.entity.Project;

public final class ProjectMapper {

    private ProjectMapper(){

    }
    public static ProjectResponse toResponse(Project project){
        return new ProjectResponse(
            project.getId(),
            project.getName(),
            project.getDescription(),
            project.getCreatedAt()
        );
        
    }
}
