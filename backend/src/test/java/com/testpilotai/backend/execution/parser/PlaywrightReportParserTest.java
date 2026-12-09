
package com.testpilotai.backend.execution.parser;

import java.time.Instant;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import org.junit.jupiter.api.Test;

import tools.jackson.databind.json.JsonMapper;

class PlaywrightReportParserTest {

    private final PlaywrightReportParser parser =
            new PlaywrightReportParser(
                    JsonMapper.builder().build()
            );

    @Test
    void shouldParseReportMetadata() {

        // Arrange
        String reportJson = """
                {
                    "config": {
                        "version": "1.65.1"
                    },
                    "stats": {
                        "startTime": "2026-12-01T10:47:56Z",
                        "duration": 18797.927
                    }
                }
                """;

        // Act
        ParsedReportMetadata result =
                parser.parseMetadata(reportJson);

        // Assert
        assertThat(result.playwrightVersion())
                .isEqualTo("1.65.1");

        assertThat(result.startAt())
                .isEqualTo(
                        Instant.parse("2026-12-01T10:47:56Z")
                );

        assertThat(result.durationMs())
                .isEqualTo(18798L);
    }

    @Test
    void shouldRejectNegativeDuration() {

        String reportJson = """
                {
                    "config": {
                        "version": "1.65.1"
                    },
                    "stats": {
                        "startTime": "2026-12-01T10:47:56Z",
                        "duration": -100
                    }
                }
                """;

        assertThatThrownBy(
                () -> parser.parseMetadata(reportJson)
        )
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("stats.duration must not be negative");
    }


    
@Test
void shouldExtractTestCaseFromNestedSuites() {

    // Arrange
    String reportJson = """
            {
                "suites": [
                    {
                        "title": "sample.spec.ts",
                        "suites": [
                            {
                                "title": "Banking Application",
                                "suites": [
                                    {
                                        "title": "Payments",
                                        "specs": [
                                            {
                                                "title": "Payment confirmation",
                                                "tests": [
                                                    {
                                                        "projectName": "chromium",
                                                        "expectedStatus": "passed",
                                                        "status": "unexpected"
                                                    }
                                                ]
                                            }
                                        ]
                                    }
                                ]
                            }
                        ]
                    }
                ]
            }
            """;

    // Act
    List<ParsedTestCases> result =
            parser.parseTestCases(reportJson);

    // Assert
    assertThat(result).hasSize(1);

    ParsedTestCases testCase = result.getFirst();

    assertThat(testCase.title())
            .isEqualTo("Payment confirmation");

    assertThat(testCase.suitePath())
            .containsExactly(
                    "Banking Application",
                    "Payments"
            );

    assertThat(testCase.playwrightProject())
            .isEqualTo("chromium");

    assertThat(testCase.expectedStatus())
            .isEqualTo("passed");

    assertThat(testCase.outcome())
            .isEqualTo("unexpected");
}



@Test
void shouldKeepSiblingSuitePathsSeparate() {

    // Arrange
    String reportJson = """
            {
                "suites": [
                    {
                        "title": "sample.spec.ts",
                        "suites": [
                            {
                                "title": "Banking Application",
                                "suites": [
                                    {
                                        "title": "Authentication",
                                        "specs": [
                                            {
                                                "title": "Successful login",
                                                "tests": [
                                                    {
                                                        "projectName": "chromium",
                                                        "expectedStatus": "passed",
                                                        "status": "expected"
                                                    }
                                                ]
                                            }
                                        ]
                                    },
                                    {
                                        "title": "Payments",
                                        "specs": [
                                            {
                                                "title": "Payment confirmation",
                                                "tests": [
                                                    {
                                                        "projectName": "chromium",
                                                        "expectedStatus": "passed",
                                                        "status": "unexpected"
                                                    }
                                                ]
                                            }
                                        ]
                                    }
                                ]
                            }
                        ]
                    }
                ]
            }
            """;

    // Act
    List<ParsedTestCases> result =
            parser.parseTestCases(reportJson);

    // Assert
    assertThat(result).hasSize(2);

    assertThat(result.get(0).suitePath())
            .containsExactly(
                    "Banking Application",
                    "Authentication"
            );

    assertThat(result.get(1).suitePath())
            .containsExactly(
                    "Banking Application",
                    "Payments"
            );
}


@Test
void shouldExtractSeparateTestCasesForEachBrowser() {

    // Arrange
    String reportJson = """
            {
                "suites": [
                    {
                        "title": "sample.spec.ts",
                        "specs": [
                            {
                                "title": "Payment confirmation",
                                "tests": [
                                    {
                                        "projectName": "chromium",
                                        "expectedStatus": "passed",
                                        "status": "expected"
                                    },
                                    {
                                        "projectName": "firefox",
                                        "expectedStatus": "passed",
                                        "status": "unexpected"
                                    },
                                    {
                                        "projectName": "webkit",
                                        "expectedStatus": "passed",
                                        "status": "flaky"
                                    }
                                ]
                            }
                        ]
                    }
                ]
            }
            """;

    // Act
    List<ParsedTestCases> result =
            parser.parseTestCases(reportJson);

    // Assert
    assertThat(result).hasSize(3);

    assertThat(result)
            .extracting(ParsedTestCases::playwrightProject)
            .containsExactly(
                    "chromium",
                    "firefox",
                    "webkit"
            );

    assertThat(result)
            .extracting(ParsedTestCases::outcome)
            .containsExactly(
                    "expected",
                    "unexpected",
                    "flaky"
            );
}

@Test
void shouldExtractTestSourceLocation() {

    // Arrange
    String reportJson = """
            {
                "suites": [
                    {
                        "title": "sample.spec.ts",
                        "specs": [
                            {
                                "id": "sample-spec-001",
                                "title": "Payment confirmation",
                                "file": "tests/sample.spec.ts",
                                "line": 21,
                                "column": 9,
                                "tests": [
                                    {
                                        "projectName": "chromium",
                                        "expectedStatus": "passed",
                                        "status": "unexpected"
                                    }
                                ]
                            }
                        ]
                    }
                ]
            }
            """;

    // Act
    ParsedTestCases result = parser
            .parseTestCases(reportJson)
            .getFirst();

    // Assert
    assertThat(result.externalSpecId())
            .isEqualTo("sample-spec-001");

    assertThat(result.filePath())
            .isEqualTo("tests/sample.spec.ts");

    assertThat(result.lineNumber())
            .isEqualTo(21);
}



@Test
void shouldSupportMissingOptionalSourceLocation() {

    String reportJson = """
            {
                "suites": [
                    {
                        "title": "sample.spec.ts",
                        "specs": [
                            {
                                "title": "Payment confirmation",
                                "tests": [
                                    {
                                        "projectName": "chromium",
                                        "expectedStatus": "passed",
                                        "status": "unexpected"
                                    }
                                ]
                            }
                        ]
                    }
                ]
            }
            """;

    ParsedTestCases result = parser
            .parseTestCases(reportJson)
            .getFirst();

    assertThat(result.externalSpecId()).isNull();
    assertThat(result.filePath()).isNull();
    assertThat(result.lineNumber()).isNull();
}



}
