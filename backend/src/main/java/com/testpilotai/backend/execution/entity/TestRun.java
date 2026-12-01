package com.testpilotai.backend.execution.entity;

import java.time.Instant;
import java.util.List;
import java.util.Map;
import java.util.UUID;

import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;

import com.testpilotai.backend.project.entity.Project;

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
@Table(name = "test_runs")
public class TestRun {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "project_id", nullable = false)
    private Project project;

    @Column(name = "report_hash", nullable = false, length = 64)
    private String reportHash;

    @Column(name = "playwright_version", length = 50)
    private String playwrightVersion;

    @Column(name = "started_at", nullable = false)
    private Instant startedAt;

    @Column(name = "duration_ms", nullable = false)
    private long durationMs;

    @JdbcTypeCode(SqlTypes.JSON)
    @Column(name = "configuration", nullable = false,
            columnDefinition = "jsonb")
    private Map<String, Object> configuration;

    @JdbcTypeCode(SqlTypes.JSON)
    @Column(name = "reported_stats", nullable = false,
            columnDefinition = "jsonb")
    private Map<String, Object> reportedStats;

    @JdbcTypeCode(SqlTypes.JSON)
    @Column(name = "report_errors", nullable = false,
            columnDefinition = "jsonb")
    private List<Map<String, Object>> reportErrors;

    @Column(name = "imported_at", nullable = false,
            updatable = false)
    private Instant importedAt;

    protected TestRun() {
    }

    public TestRun(
            Project project,
            String reportHash,
            String playwrightVersion,
            Instant startedAt,
            long durationMs,
            Map<String, Object> configuration,
            Map<String, Object> reportedStats,
            List<Map<String, Object>> reportErrors) {

        this.project = project;
        this.reportHash = reportHash;
        this.playwrightVersion = playwrightVersion;
        this.startedAt = startedAt;
        this.durationMs = durationMs;
        this.configuration = configuration;
        this.reportedStats = reportedStats;
        this.reportErrors = reportErrors;
        this.importedAt = Instant.now();
    }

    public UUID getId() {
        return id;
    }

    public Project getProject() {
        return project;
    }

    public String getReportHash() {
        return reportHash;
    }

    public String getPlaywrightVersion() {
        return playwrightVersion;
    }

    public Instant getStartedAt() {
        return startedAt;
    }

    public long getDurationMs() {
        return durationMs;
    }

    public Map<String, Object> getConfiguration() {
        return configuration;
    }

    public Map<String, Object> getReportedStats() {
        return reportedStats;
    }

    public List<Map<String, Object>> getReportErrors() {
        return reportErrors;
    }

    public Instant getImportedAt() {
        return importedAt;
    }
}