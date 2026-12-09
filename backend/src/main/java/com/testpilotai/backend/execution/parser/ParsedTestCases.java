package com.testpilotai.backend.execution.parser;

import java.util.List;

public record ParsedTestCases(
        String externalSpecId,
        String title,
        List<String> suitePath,
        String filePath,
        Integer lineNumber,
        String playwrightProject,
        String expectedStatus,
        String outcome
) {
}