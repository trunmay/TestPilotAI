package com.testpilotai.backend.execution.repository;

import java.util.List;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

import com.testpilotai.backend.execution.entity.TestAttempt;

public interface TestAttemptRepository
        extends JpaRepository<TestAttempt, UUID> {

    List<TestAttempt>
        findByTestCaseResult_IdOrderByRetryNumberAsc(
            UUID testCaseResultId);
}