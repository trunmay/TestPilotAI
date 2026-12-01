package com.testpilotai.backend.execution.repository;

import java.util.List;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

import com.testpilotai.backend.execution.entity.TestAttachment;

public interface TestAttachmentRepository
        extends JpaRepository<TestAttachment, UUID> {

    List<TestAttachment> findByTestAttempt_Id(
            UUID testAttemptId);
}