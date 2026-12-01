package com.testpilotai.backend.execution.entity;

import java.time.Instant;
import java.util.List;
import java.util.Map;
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
@Table(name = "test_attempts")
public class TestAttempt {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "test_case_result_id", nullable = false)
    private TestCaseResult testCaseResult;

    @Column(name = "retry_number", nullable = false)
    private int retryNumber;

    @Column(name = "status", nullable = false, length = 30)
    private String status;

    @Column(name = "duration_ms", nullable = false)
    private long durationMs;

    @Column(name = "started_at")
    private Instant startedAt;

    @JdbcTypeCode(SqlTypes.JSON)
    @Column(name = "stdout", nullable = false,
            columnDefinition = "jsonb")
    private List<Map<String, Object>> stdout;

    @JdbcTypeCode(SqlTypes.JSON)
    @Column(name = "stderr", nullable = false,
            columnDefinition = "jsonb")
    private List<Map<String, Object>> stderr;

    protected TestAttempt() {
    }

    public TestAttempt(
            TestCaseResult testCaseResult,
            int retryNumber,
            String status,
            long durationMs,
            Instant startedAt,
            List<Map<String, Object>> stdout,
            List<Map<String, Object>> stderr) {

        this.testCaseResult = testCaseResult;
        this.retryNumber = retryNumber;
        this.status = status;
        this.durationMs = durationMs;
        this.startedAt = startedAt;
        this.stdout = stdout;
        this.stderr = stderr;
    }

    public UUID getId() {
        return id;
    }

    public TestCaseResult getTestCaseResult() {
        return testCaseResult;
    }

    public int getRetryNumber() {
        return retryNumber;
    }

    public String getStatus() {
        return status;
    }

    public long getDurationMs() {
        return durationMs;
    }

    public Instant getStartedAt() {
        return startedAt;
    }

    public List<Map<String, Object>> getStdout() {
        return stdout;
    }

    public List<Map<String, Object>> getStderr() {
        return stderr;
    }
}