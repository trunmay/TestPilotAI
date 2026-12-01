package com.testpilotai.backend.execution.entity;

import java.util.UUID;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "test_errors")
public class TestError {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "test_attempt_id", nullable = false)
    private TestAttempt testAttempt;

    @Column(name = "error_index", nullable = false)
    private int errorIndex;

    @Column(name = "message", nullable = false,
            columnDefinition = "text")
    private String message;

    @Column(name = "stack_trace", columnDefinition = "text")
    private String stackTrace;

    @Column(name = "source_file", columnDefinition = "text")
    private String sourceFile;

    @Column(name = "source_line")
    private Integer sourceLine;

    @Column(name = "source_column")
    private Integer sourceColumn;

    @Column(name = "source_snippet", columnDefinition = "text")
    private String sourceSnippet;

    protected TestError() {
    }

    public TestError(
            TestAttempt testAttempt,
            int errorIndex,
            String message,
            String stackTrace,
            String sourceFile,
            Integer sourceLine,
            Integer sourceColumn,
            String sourceSnippet) {

        this.testAttempt = testAttempt;
        this.errorIndex = errorIndex;
        this.message = message;
        this.stackTrace = stackTrace;
        this.sourceFile = sourceFile;
        this.sourceLine = sourceLine;
        this.sourceColumn = sourceColumn;
        this.sourceSnippet = sourceSnippet;
    }

    public UUID getId() {
        return id;
    }

    public TestAttempt getTestAttempt() {
        return testAttempt;
    }

    public int getErrorIndex() {
        return errorIndex;
    }

    public String getMessage() {
        return message;
    }

    public String getStackTrace() {
        return stackTrace;
    }

    public String getSourceFile() {
        return sourceFile;
    }

    public Integer getSourceLine() {
        return sourceLine;
    }

    public Integer getSourceColumn() {
        return sourceColumn;
    }

    public String getSourceSnippet() {
        return sourceSnippet;
    }
}