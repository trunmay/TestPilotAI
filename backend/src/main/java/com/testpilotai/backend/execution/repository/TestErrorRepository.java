package com.testpilotai.backend.execution.repository;

import java.util.List;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

import com.testpilotai.backend.execution.entity.TestError;

public interface TestErrorRepository
        extends JpaRepository<TestError, UUID> {

    List<TestError> findByTestAttempt_IdOrderByErrorIndexAsc(
            UUID testAttemptId);
}