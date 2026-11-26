package com.testpilotai.backend.project.dto;

import org.junit.jupiter.api.AfterAll;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.NullAndEmptySource;
import org.junit.jupiter.params.provider.ValueSource;

import jakarta.validation.Validation;
import jakarta.validation.Validator;
import jakarta.validation.ValidatorFactory;

class CreateProjectRequestTest {

    private static ValidatorFactory factory;
    private static Validator validator;

    @BeforeAll
    static void setUp() {
        factory = Validation.buildDefaultValidatorFactory();
        validator = factory.getValidator();
    }

    @AfterAll
    static void tearDown() {
        factory.close();
    }

    @Test
    void shouldAcceptValidProject() {
        var request = new CreateProjectRequest(
            "Banking Application",
            "Playwright automation suite"
        );

        assertTrue(validator.validate(request).isEmpty());
    }

    @ParameterizedTest
    @NullAndEmptySource
    @ValueSource(strings = {"   "})
    void shouldRejectInvalidProjectName(String name) {
        var request = new CreateProjectRequest(
            name, "Valid description"
        );

        assertFalse(validator.validate(request).isEmpty());
    }

    @Test
    void shouldAcceptNameAtMaximumLength() {
        var request = new CreateProjectRequest(
            "A".repeat(100), null
        );

        assertTrue(validator.validate(request).isEmpty());
    }

    @Test
    void shouldRejectNameExceedingMaximumLength() {
        var request = new CreateProjectRequest(
            "A".repeat(101), null
        );

        assertFalse(validator.validate(request).isEmpty());
    }

    @Test
    void shouldAcceptDescriptionAtMaximumLength() {
        var request = new CreateProjectRequest(
            "Banking", "A".repeat(500)
        );

        assertTrue(validator.validate(request).isEmpty());
    }

    @Test
    void shouldRejectDescriptionExceedingMaximumLength() {
        var request = new CreateProjectRequest(
            "Banking", "A".repeat(501)
        );

        assertFalse(validator.validate(request).isEmpty());
    }

    @Test
    void shouldAcceptNullDescription() {
        var request = new CreateProjectRequest(
            "Banking", null
        );

        assertTrue(validator.validate(request).isEmpty());
    }
}
