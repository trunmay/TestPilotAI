package com.testpilotai.backend.mapper;

import com.testpilotai.backend.project.dto.ProjectResponse;
import com.testpilotai.backend.project.entity.Project;
import com.testpilotai.backend.project.mapping.ProjectMapper;

import org.junit.jupiter.api.Test;

import java.time.Instant;
import java.util.UUID;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.*;

class ProjectMapperTest {

    @Test
    void shouldMapProjectToResponse() {

        // Arrange
        UUID id = UUID.randomUUID();
        Instant createdAt = Instant.now();

        Project project = mock(Project.class);

        when(project.getId()).thenReturn(id);
        when(project.getName()).thenReturn("TestPilot Demo");
        when(project.getDescription()).thenReturn("Automation");
        when(project.getCreatedAt()).thenReturn(createdAt);

        // Act
        ProjectResponse response = ProjectMapper.toResponse(project);

        // Assert
        assertThat(response.id()).isEqualTo(id);

        assertThat(response.name())
                .isEqualTo("TestPilot Demo");

        assertThat(response.description())
                .isEqualTo("Automation");

        assertThat(response.createdAt())
                .isEqualTo(createdAt);
    }

    @Test
    void shouldMapProjectWithNullDescription() {

        // Arrange
        Project project = new Project("TestPilot Demo", null);

        // Act
        ProjectResponse response =
                ProjectMapper.toResponse(project);

        // Assert
        assertThat(response.name())
                .isEqualTo("TestPilot Demo");

        assertThat(response.description()).isNull();
    }
}