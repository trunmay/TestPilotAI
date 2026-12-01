package com.testpilotai.backend.execution.entity;

import java.util.List;
import java.util.UUID;

import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;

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
@Table(name = "test_case_results")
public class TestCaseResult {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "test_run_id", nullable = false)
    private TestRun testRun;

    @Column(name = "external_spec_id", columnDefinition = "text")
    private String externalSpecId;

    @Column(name = "title", nullable = false,
            columnDefinition = "text")
    private String title;

    @JdbcTypeCode(SqlTypes.JSON)
    @Column(name = "suite_path", nullable = false,
            columnDefinition = "jsonb")
    private List<String> suitePath;

    @Column(name = "file_path", columnDefinition = "text")
    private String filePath;

    @Column(name = "line_number")
    private Integer lineNumber;

    @Column(name = "playwright_project",
            columnDefinition = "text")
    private String playwrightProject;

    @Column(name = "expected_status", nullable = false,
            length = 30)
    private String expectedStatus;

    @Column(name = "outcome", nullable = false, length = 30)
    private String outcome;

    protected TestCaseResult() {
    }

    public TestCaseResult(
            TestRun testRun,
            String externalSpecId,
            String title,
            List<String> suitePath,
            String filePath,
            Integer lineNumber,
            String playwrightProject,
            String expectedStatus,
            String outcome) {

        this.testRun = testRun;
        this.externalSpecId = externalSpecId;
        this.title = title;
        this.suitePath = suitePath;
        this.filePath = filePath;
        this.lineNumber = lineNumber;
        this.playwrightProject = playwrightProject;
        this.expectedStatus = expectedStatus;
        this.outcome = outcome;
    }

    public UUID getId() {
        return id;
    }

    public TestRun getTestRun() {
        return testRun;
    }

    public String getExternalSpecId() {
        return externalSpecId;
    }

    public String getTitle() {
        return title;
    }

    public List<String> getSuitePath() {
        return suitePath;
    }

    public String getFilePath() {
        return filePath;
    }

    public Integer getLineNumber() {
        return lineNumber;
    }

    public String getPlaywrightProject() {
        return playwrightProject;
    }

    public String getExpectedStatus() {
        return expectedStatus;
    }

    public String getOutcome() {
        return outcome;
    }
}