package com.testpilotai.backend.execution.parser;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Component;

import tools.jackson.databind.JsonNode;
import tools.jackson.databind.json.JsonMapper;

@Component 
public class PlaywrightReportParser {
    private final JsonMapper jsonMapper;

    public PlaywrightReportParser(JsonMapper jsonMapper){
        this.jsonMapper = jsonMapper;

    }

  public ParsedReportMetadata parseMetadata(String reportJson) {

        JsonNode root = jsonMapper.readTree(reportJson);

        JsonNode config = root.path("config");
        JsonNode stats = root.path("stats");

        String playwrightVersion = requiredString(
                config.path("version"), "config.version"
        );

        Instant startedAt = Instant.parse(
                requiredString(stats.path("startTime"),
                        "stats.startTime")
        );

        JsonNode durationNode = stats.path("duration");

        if (!durationNode.isNumber()) {
            throw new IllegalArgumentException(
                    "stats.duration must be a number"
            );
        }

        BigDecimal duration = durationNode.decimalValue();

        if (duration.signum() < 0) {
            throw new IllegalArgumentException(
                    "stats.duration must not be negative"
            );
        }

        long durationMs = duration
                .setScale(0, RoundingMode.HALF_UP)
                .longValueExact();

        return new ParsedReportMetadata(
                playwrightVersion,
                startedAt,
                durationMs
        );
    }

    private String requiredString(JsonNode node, String field) {

        if (!node.isString() || node.asString().isBlank()) {
            throw new IllegalArgumentException(
                    field + " must be a non-empty string"
            );
        }

        return node.asString();
    }


    public List<ParsedTestCases> parseTestCases(String reportJson){
        JsonNode root = jsonMapper.readTree(reportJson);
        JsonNode suites = root.path("suites");
          if (!suites.isArray()) {
        throw new IllegalArgumentException(
                "suites must be an array"
        );
    }

    List<ParsedTestCases> testCases = new ArrayList<>();
    for(JsonNode suite : suites){
        //parseSuite(suite, new ArrayList<>(), testCases);
        traverseSuite(suite, List.of(), testCases,true);


    }
    return List.copyOf(testCases);


    
}



private void traverseSuite(
        JsonNode suite,
        List<String> parentPath,
        List<ParsedTestCases> testCases,
        boolean fileSuite
) {

    List<String> currentPath = new ArrayList<>(parentPath);

    if (!fileSuite) {
        currentPath.add(
                requiredString(
                        suite.path("title"),
                        "suite.title"
                )
        );
    }

    // Process specifications in the current suite
    
for (JsonNode spec : suite.path("specs")) {

    String externalSpecId = optionalString(
            spec.path("id")
    );

    String title = requiredString(
            spec.path("title"),
            "spec.title"
    );

    String filePath = optionalString(
            spec.path("file")
    );

    Integer lineNumber = optionalPositiveInteger(
            spec.path("line"),
            "spec.line"
    );

    for (JsonNode test : spec.path("tests")) {

        ParsedTestCases parsedTestCases =
                new ParsedTestCases(
                        externalSpecId,
                        title,
                        List.copyOf(currentPath),
                        filePath,
                        lineNumber,
                        requiredString(
                                test.path("projectName"),
                                "test.projectName"
                        ),
                        requiredString(
                                test.path("expectedStatus"),
                                "test.expectedStatus"
                        ),
                        requiredString(
                                test.path("status"),
                                "test.status"
                        )
                );

        testCases.add(parsedTestCases);
    }
}


    // Recursively process nested suites
    for (JsonNode childSuite : suite.path("suites")) {

        traverseSuite(
                childSuite,
                currentPath,
                testCases,
                false
        );
    }
}

private String optionalString(JsonNode node) {

    if (node.isMissingNode() || node.isNull()) {
        return null;
    }

    if (!node.isString()) {
        throw new IllegalArgumentException(
                "Expected a string value"
        );
    }

    String value = node.asString();

    return value.isBlank() ? null : value;
}
private Integer optionalPositiveInteger(
        JsonNode node,
        String field
) {

    if (node.isMissingNode() || node.isNull()) {
        return null;
    }

    if (!node.isIntegralNumber()) {
        throw new IllegalArgumentException(
                field + " must be an integer"
        );
    }

    int value = node.decimalValue().intValueExact();

    if (value <= 0) {
        throw new IllegalArgumentException(
                field + " must be positive"
        );
    }

    return value;
}

}
