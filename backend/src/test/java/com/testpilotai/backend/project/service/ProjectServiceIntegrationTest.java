package com.testpilotai.backend.project.service;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.annotation.Import;

import com.testpilotai.backend.config.TestcontainersConfiguration;
import com.testpilotai.backend.project.entity.Project;
import com.testpilotai.backend.project.repository.ProjectRepository;

@SpringBootTest
@Import(TestcontainersConfiguration.class)
class ProjectServiceIntegrationTest {

    @Autowired
    private ProjectService projectService;

    @Autowired
    private ProjectRepository projectRepository;

    @Test
    void shouldCreateAndPersistProject() {

        // Arrange
        String name = "Integration Test Project";
        String description = "Verifying transaction commit";

        // Act
        Project createdProject = projectService.createProject(
                name, description);

        // Assert
        assertNotNull(createdProject.getId());

        Optional<Project> persistedProject =
                projectRepository.findById(createdProject.getId());

        assertTrue(persistedProject.isPresent(),
                "Project must be persisted in the database");

        Project savedProject = persistedProject.orElseThrow();

        assertEquals(createdProject.getId(), savedProject.getId());
        assertEquals(name, savedProject.getName());
        assertEquals(description, savedProject.getDescription());
        assertNotNull(savedProject.getCreatedAt());
    }
}