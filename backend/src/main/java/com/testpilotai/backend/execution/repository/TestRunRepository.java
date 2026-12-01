package com.testpilotai.backend.execution.repository;

import java.util.List;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

import com.testpilotai.backend.execution.entity.TestRun;

public interface TestRunRepository
        extends JpaRepository<TestRun, UUID> {

    boolean existsByProject_IdAndReportHash(
            UUID projectId, String reportHash);

    List<TestRun> findByProject_IdOrderByStartedAtDesc(
            UUID projectId);
}