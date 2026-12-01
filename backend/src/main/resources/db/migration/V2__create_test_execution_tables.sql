CREATE TABLE test_runs (
    id UUID PRIMARY KEY,
    project_id UUID NOT NULL,
    report_hash VARCHAR(64) NOT NULL,
    playwright_version VARCHAR(50),
    started_at TIMESTAMPTZ NOT NULL,
    duration_ms BIGINT NOT NULL,
    configuration JSONB NOT NULL DEFAULT '{}',
    reported_stats JSONB NOT NULL DEFAULT '{}',
    report_errors JSONB NOT NULL DEFAULT '[]',
    imported_at TIMESTAMPTZ NOT NULL DEFAULT CURRENT_TIMESTAMP,

    CONSTRAINT fk_test_runs_project
        FOREIGN KEY (project_id)
        REFERENCES projects(id),

    CONSTRAINT uk_test_runs_project_report_hash
        UNIQUE (project_id, report_hash),

    CONSTRAINT chk_test_runs_duration
        CHECK (duration_ms >= 0)
);

CREATE TABLE test_case_results (
    id UUID PRIMARY KEY,
    test_run_id UUID NOT NULL,
    external_spec_id TEXT,
    title TEXT NOT NULL,
    suite_path JSONB NOT NULL DEFAULT '[]',
    file_path TEXT,
    line_number INTEGER,
    playwright_project TEXT,
    expected_status VARCHAR(30) NOT NULL,
    outcome VARCHAR(30) NOT NULL,

    CONSTRAINT fk_test_case_results_run
        FOREIGN KEY (test_run_id)
        REFERENCES test_runs(id)
        ON DELETE CASCADE
);

CREATE INDEX idx_test_case_results_run
    ON test_case_results(test_run_id);


    CREATE TABLE test_attempts (
    id UUID PRIMARY KEY,
    test_case_result_id UUID NOT NULL,
    retry_number INTEGER NOT NULL,
    status VARCHAR(30) NOT NULL,
    duration_ms BIGINT NOT NULL,
    started_at TIMESTAMPTZ,
    stdout JSONB NOT NULL DEFAULT '[]',
    stderr JSONB NOT NULL DEFAULT '[]',

    CONSTRAINT fk_test_attempts_case_result
        FOREIGN KEY (test_case_result_id)
        REFERENCES test_case_results(id)
        ON DELETE CASCADE,

    CONSTRAINT uk_test_attempts_retry
        UNIQUE (test_case_result_id, retry_number),

    CONSTRAINT chk_test_attempts_retry
        CHECK (retry_number >= 0),

    CONSTRAINT chk_test_attempts_duration
        CHECK (duration_ms >= 0)
);

CREATE TABLE test_errors (
    id UUID PRIMARY KEY,
    test_attempt_id UUID NOT NULL,
    error_index INTEGER NOT NULL,
    message TEXT NOT NULL,
    stack_trace TEXT,
    source_file TEXT,
    source_line INTEGER,
    source_column INTEGER,
    source_snippet TEXT,

    CONSTRAINT fk_test_errors_attempt
        FOREIGN KEY (test_attempt_id)
        REFERENCES test_attempts(id)
        ON DELETE CASCADE,

    CONSTRAINT uk_test_errors_index
        UNIQUE (test_attempt_id, error_index),

    CONSTRAINT chk_test_errors_index
        CHECK (error_index >= 0)
);


CREATE TABLE test_attachments (
    id UUID PRIMARY KEY,
    test_attempt_id UUID NOT NULL,
    name TEXT NOT NULL,
    content_type TEXT,
    reference_path TEXT,

    CONSTRAINT fk_test_attachments_attempt
        FOREIGN KEY (test_attempt_id)
        REFERENCES test_attempts(id)
        ON DELETE CASCADE
);

CREATE INDEX idx_test_attachments_attempt
    ON test_attachments(test_attempt_id);

    