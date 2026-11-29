package com.testpilotai.backend.project.service;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import static org.assertj.core.api.Assertions.assertThat;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import static org.mockito.ArgumentMatchers.any;
import org.mockito.Mock;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import org.mockito.junit.jupiter.MockitoExtension;

import com.testpilotai.backend.project.entity.Project;
import com.testpilotai.backend.project.repository.ProjectRepository;

@ExtendWith(MockitoExtension.class)
class ProjectServiceTest {

    @Mock
    private ProjectRepository projectRepository;

    private ProjectService projectService;

    @BeforeEach
    @SuppressWarnings("unused")
    void setUp() {
        projectService = new ProjectService(projectRepository);
    }

    @Test
    void shouldCreateProject() {

        // Arrange
        when(projectRepository.save(any(Project.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));

        // Act
        Project result = projectService.createProject(
                "TestPilot Demo",
                "Playwright automation"
        );

        // Assert
        assertThat(result.getName())
                .isEqualTo("TestPilot Demo");

        assertThat(result.getDescription())
                .isEqualTo("Playwright automation");

        assertThat(result.getCreatedAt()).isNotNull();

        verify(projectRepository, times(1))
                .save(any(Project.class));
    }

    @Test
    void shouldRetrieveExistingProject() {

        // Arrange
        UUID id = UUID.randomUUID();

        Project project = new Project(
                "TestPilot Demo", "Automation"
        );

        when(projectRepository.findById(id))
                .thenReturn(Optional.of(project));

        // Act
        Optional<Project> result =
                projectService.getProjectById(id);

        // Assert
        assertThat(result).contains(project);

        verify(projectRepository).findById(id);
    }

    @Test
    void shouldReturnEmptyWhenProjectDoesNotExist() {

        // Arrange
        UUID id = UUID.randomUUID();

        when(projectRepository.findById(id))
                .thenReturn(Optional.empty());

        // Act
        Optional<Project> result =
                projectService.getProjectById(id);

        // Assert
        assertThat(result).isEmpty();

        verify(projectRepository).findById(id);
    }

    @Test
    void shouldRetrieveAllProjects() {

        // Arrange
        List<Project> projects = List.of(
                new Project("Project A", "Description A"),
                new Project("Project B", "Description B")
        );

        when(projectRepository.findAll())
                .thenReturn(projects);

        // Act
        List<Project> result =
                projectService.getAllProjects();

        // Assert
        assertThat(result).containsExactlyElementsOf(projects);

        verify(projectRepository).findAll();
    }
}