package com.testpilotai.backend.project.controller;

import java.time.Instant;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.junit.jupiter.api.Test;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.verifyNoInteractions;
import static org.mockito.Mockito.when;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.context.annotation.Import;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.header;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import com.testpilotai.backend.common.exception.GlobalExceptionHandler;
import com.testpilotai.backend.controller.ProjectController;
import com.testpilotai.backend.project.entity.Project;
import com.testpilotai.backend.project.service.ProjectService;
@WebMvcTest(ProjectController.class)
@Import(GlobalExceptionHandler.class)
class ProjectControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private ProjectService projectService;

    @Test
    void shouldCreateProjectSuccessfully() throws Exception {

        // Arrange
        UUID projectId = UUID.randomUUID();
        Instant createdAt = Instant.parse("2026-11-30T10:00:00Z");

        Project project = mock(Project.class);

        when(project.getId()).thenReturn(projectId);
        when(project.getName()).thenReturn("TestPilot Demo");
        when(project.getDescription()).thenReturn("Automation suite");
        when(project.getCreatedAt()).thenReturn(createdAt);

        when(projectService.createProject(
                "TestPilot Demo",
                "Automation suite"))
                .thenReturn(project);

        String requestBody = """
                {
                    "name": "TestPilot Demo",
                    "description": "Automation suite"
                }
                """;

        // Act and Assert
        mockMvc.perform(post("/api/v1/projects")
                .contentType(MediaType.APPLICATION_JSON)
                .content(requestBody))
                .andExpect(status().isCreated())
                .andExpect(header().string(
                        "Location",
                        "/api/v1/projects/" + projectId))
                .andExpect(jsonPath("$.id")
                        .value(projectId.toString()))
                .andExpect(jsonPath("$.name")
                        .value("TestPilot Demo"))
                .andExpect(jsonPath("$.description")
                        .value("Automation suite"))
                .andExpect(jsonPath("$.createdAt")
                        .value(createdAt.toString()));

        verify(projectService, times(1))
                .createProject("TestPilot Demo", "Automation suite");
    }

    @Test
void shouldReturnAllProjects() throws Exception {

    // Arrange
    UUID projectId = UUID.randomUUID();

    Instant createdAt = Instant.parse(
            "2026-11-30T10:00:00Z");

    Project project = mock(Project.class);

    when(project.getId()).thenReturn(projectId);
    when(project.getName()).thenReturn("TestPilot Demo");
    when(project.getDescription()).thenReturn("Automation suite");
    when(project.getCreatedAt()).thenReturn(createdAt);

    when(projectService.getAllProjects())
            .thenReturn(List.of(project));

    // Act and Assert
    mockMvc.perform(get("/api/v1/projects"))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.length()").value(1))
            .andExpect(jsonPath("$[0].id")
                    .value(projectId.toString()))
            .andExpect(jsonPath("$[0].name")
                    .value("TestPilot Demo"))
            .andExpect(jsonPath("$[0].description")
                    .value("Automation suite"))
            .andExpect(jsonPath("$[0].createdAt")
                    .value(createdAt.toString()));

    verify(projectService, times(1)).getAllProjects();
}
@Test
void shouldReturnProjectById() throws Exception {

    // Arrange
    UUID projectId = UUID.randomUUID();

    Instant createdAt = Instant.parse(
            "2026-11-30T10:00:00Z");

    Project project = mock(Project.class);

    when(project.getId()).thenReturn(projectId);
    when(project.getName()).thenReturn("TestPilot Demo");
    when(project.getDescription()).thenReturn("Automation suite");
    when(project.getCreatedAt()).thenReturn(createdAt);

    when(projectService.getProjectById(projectId))
            .thenReturn(Optional.of(project));

    // Act and Assert
    mockMvc.perform(get("/api/v1/projects/{id}", projectId))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.id")
                    .value(projectId.toString()))
            .andExpect(jsonPath("$.name")
                    .value("TestPilot Demo"))
            .andExpect(jsonPath("$.description")
                    .value("Automation suite"))
            .andExpect(jsonPath("$.createdAt")
                    .value(createdAt.toString()));

    verify(projectService, times(1))
            .getProjectById(projectId);
}

@Test
void shouldReturnNotFoundWhenProjectDoesNotExist() throws Exception {

    // Arrange
    UUID projectId = UUID.randomUUID();

    when(projectService.getProjectById(projectId))
            .thenReturn(Optional.empty());

    // Act and Assert
    mockMvc.perform(get("/api/v1/projects/{id}", projectId))
            .andExpect(status().isNotFound())
            .andExpect(jsonPath("$.status").value(404))
            .andExpect(jsonPath("$.title")
                    .value("Project Not Found"))
            .andExpect(jsonPath("$.detail")
                    .value("Project not found with id: " + projectId));

    verify(projectService, times(1))
            .getProjectById(projectId);
}


@Test
void shouldRejectProjectWithoutName() throws Exception {

    // Arrange
    String requestBody = """
            {
                "description": "Automation suite"
            }
            """;

    // Act and Assert
    mockMvc.perform(post("/api/v1/projects")
            .contentType(MediaType.APPLICATION_JSON)
            .content(requestBody))
            .andExpect(status().isBadRequest())
            .andExpect(jsonPath("$.status").value(400))
            .andExpect(jsonPath("$.title")
                    .value("Validation Error"))
            .andExpect(jsonPath("$.detail")
                    .value("Request validation failed"))
            .andExpect(jsonPath("$.errors.name")
                    .value("Project name is required"));

    verifyNoInteractions(projectService);
}


@Test
void shouldRejectProjectWithInvalidFieldLengths() throws Exception {

    // Arrange
    String name = "A".repeat(101);
    String description = "B".repeat(501);

    String requestBody = """
            {
                "name": "%s",
                "description": "%s"
            }
            """.formatted(name, description);

    // Act and Assert
    mockMvc.perform(post("/api/v1/projects")
            .contentType(MediaType.APPLICATION_JSON)
            .content(requestBody))
            .andExpect(status().isBadRequest())
            .andExpect(jsonPath("$.status").value(400))
            .andExpect(jsonPath("$.title")
                    .value("Validation Error"))
            .andExpect(jsonPath("$.detail")
                    .value("Request validation failed"))
            .andExpect(jsonPath("$.errors.name")
                    .value("Project name must not exceed 100 characters"))
            .andExpect(jsonPath("$.errors.description")
                    .value("Description must not exceed 500 characters"));

    verifyNoInteractions(projectService);
}

@Test
void shouldReturnEmptyListWhenNoProjectsExist() throws Exception {

    // Arrange
    when(projectService.getAllProjects())
            .thenReturn(List.of());

    // Act and Assert
    mockMvc.perform(get("/api/v1/projects"))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$").isArray())
            .andExpect(jsonPath("$.length()").value(0));

    verify(projectService, times(1)).getAllProjects();
}
}