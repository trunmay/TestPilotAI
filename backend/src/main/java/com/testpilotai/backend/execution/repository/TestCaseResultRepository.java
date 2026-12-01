package com.testpilotai.backend.execution.repository;

import java.util.List;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

import com.testpilotai.backend.execution.entity.TestCaseResult;

public interface TestCaseResultRepository
        extends JpaRepository<TestCaseResult, UUID> {

    List<TestCaseResult> findByTestRun_Id(
            UUID testRunId);

    List<TestCaseResult> findByTestRun_IdAndOutcome(
            UUID testRunId, String outcome);
}