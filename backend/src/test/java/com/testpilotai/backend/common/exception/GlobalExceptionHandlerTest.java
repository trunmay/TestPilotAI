package com.testpilotai.backend.common.exception;

import java.util.Map;
import java.util.UUID;

import static org.assertj.core.api.Assertions.assertThat;
import org.junit.jupiter.api.Test;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;
import org.springframework.http.ProblemDetail;
import org.springframework.validation.BeanPropertyBindingResult;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;

import com.testpilotai.backend.project.exception.ProjectNotFoundException;

class GlobalExceptionHandlerTest {

    private final GlobalExceptionHandler handler =
            new GlobalExceptionHandler();

    @Test
    void shouldHandleProjectNotFoundException() {

        // Arrange
        UUID id = UUID.randomUUID();

        ProjectNotFoundException exception =
                new ProjectNotFoundException(id);

        // Act
        ProblemDetail response =
                handler.handleProjectNotFound(exception);

        // Assert
        assertThat(response.getStatus()).isEqualTo(404);

        assertThat(response.getTitle())
                .isEqualTo("Project Not Found");

        assertThat(response.getDetail())
                .isEqualTo("Project not found with id: " + id);
    }

    @Test
    void shouldHandleValidationException() {

        // Arrange
        BeanPropertyBindingResult bindingResult =
                new BeanPropertyBindingResult(
                        new Object(), "request"
                );

        bindingResult.addError(
                new FieldError(
                        "request",
                        "name",
                        "Project name is required"
                )
        );

        MethodArgumentNotValidException exception =
                mock(MethodArgumentNotValidException.class);

        when(exception.getBindingResult())
                .thenReturn(bindingResult);

        // Act
        ProblemDetail response =
                handler.handleValidationException(exception);

        // Assert
        assertThat(response.getStatus()).isEqualTo(400);

        assertThat(response.getTitle())
                .isEqualTo("Validation Error");

        assertThat(response.getProperties())
                .containsEntry(
                        "errors",
                        Map.of("name", "Project name is required")
                );
    }
}