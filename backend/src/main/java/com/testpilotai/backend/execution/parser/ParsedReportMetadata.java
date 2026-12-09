package com.testpilotai.backend.execution.parser;

import java.time.Instant;

public record ParsedReportMetadata (
String playwrightVersion,
Instant startAt,
long durationMs



){
    
}
