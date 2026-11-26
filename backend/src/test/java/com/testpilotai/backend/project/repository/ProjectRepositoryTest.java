package com.testpilotai.backend.project.repository;

import java.util.Optional;
import java.util.UUID;

import static org.assertj.core.api.Assertions.assertThat;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.annotation.Import;
import org.springframework.transaction.annotation.Transactional;

import com.testpilotai.backend.config.TestcontainersConfiguration;
import com.testpilotai.backend.project.entity.Project;
import com.testpilotai.backend.repository.ProjectRepository;

import jakarta.persistence.EntityManager;

@SpringBootTest
@Import(TestcontainersConfiguration.class)
@Transactional
class ProjectRepositoryTest {

    @Autowired
    private ProjectRepository projectRepository;

    @Autowired
    private EntityManager entityManager;

    @Test
    void shouldSaveAndRetrieveProject() {

        // Arrange
        Project project = new Project(
                "TestPilot Demo",
                "Playwright automation project"
        );

        // Act
        Project savedProject =
                projectRepository.saveAndFlush(project);

        UUID projectId = savedProject.getId();

        entityManager.clear();

        Optional<Project> retrievedProject =
                projectRepository.findById(projectId);

        // Assert
        assertThat(projectId).isNotNull();
        assertThat(retrievedProject).isPresent();

        Project result = retrievedProject.orElseThrow();

        assertThat(result.getName())
                .isEqualTo("TestPilot Demo");

        assertThat(result.getDescription())
                .isEqualTo("Playwright automation project");

        assertThat(result.getCreatedAt()).isNotNull();
    }

    @Test
    void shouldReturnEmptyWhenProjectDoesNotExist() {

        // Arrange
        UUID nonExistingId = UUID.randomUUID();

        // Act
        Optional<Project> result =
                projectRepository.findById(nonExistingId);

        // Assert
        assertThat(result).isEmpty();
    }
}