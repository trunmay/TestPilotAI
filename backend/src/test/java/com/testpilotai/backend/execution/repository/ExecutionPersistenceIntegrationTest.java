
package com.testpilotai.backend.execution.repository;

import java.time.Instant;
import java.util.List;
import java.util.Map;

import static org.assertj.core.api.Assertions.assertThat;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.annotation.Import;
import org.springframework.transaction.annotation.Transactional;

import com.testpilotai.backend.config.TestcontainersConfiguration;
import com.testpilotai.backend.execution.entity.TestAttachment;
import com.testpilotai.backend.execution.entity.TestAttempt;
import com.testpilotai.backend.execution.entity.TestCaseResult;
import com.testpilotai.backend.execution.entity.TestError;
import com.testpilotai.backend.execution.entity.TestRun;
import com.testpilotai.backend.project.entity.Project;
import com.testpilotai.backend.project.repository.ProjectRepository;

import jakarta.persistence.EntityManager;

@SpringBootTest
@Import(TestcontainersConfiguration.class)
@Transactional
class ExecutionPersistenceIntegrationTest {

    @Autowired
    private ProjectRepository projectRepository;

    @Autowired
    private TestRunRepository testRunRepository;

    @Autowired
    private TestCaseResultRepository testCaseResultRepository;

    @Autowired
    private TestAttemptRepository testAttemptRepository;

    @Autowired
    private TestErrorRepository testErrorRepository;

    @Autowired
    private TestAttachmentRepository testAttachmentRepository;

    @Autowired
    private EntityManager entityManager;

    @Test
    void shouldPersistAndRetrieveCompleteTestExecution() {

        // Arrange: Create a project
        Project project = projectRepository.save(
                new Project(
                        "Banking Application",
                        "Playwright regression suite"
                )
        );

        Instant startedAt =
                Instant.parse("2026-12-01T10:47:56Z");

        // Create a test run
        TestRun testRun = testRunRepository.save(
                new TestRun(
                        project,
                        "a".repeat(64),
                        "1.65.1",
                        startedAt,
                        2000L,
                        Map.of("workers", 1, "retries", 0),
                        Map.of("unexpected", 1),
                        List.of()
                )
        );

        // Create a test case result
        TestCaseResult testCaseResult =
                testCaseResultRepository.save(
                        new TestCaseResult(
                                testRun,
                                "sample-spec-001",
                                "should display payment confirmation",
                                List.of("Banking Application", "Payments"),
                                "sample.spec.ts",
                                21,
                                "chromium",
                                "passed",
                                "unexpected"
                        )
                );

        // Create a failed attempt
        TestAttempt testAttempt = testAttemptRepository.save(
                new TestAttempt(
                        testCaseResult,
                        0,
                        "failed",
                        1080L,
                        startedAt,
                        List.of(Map.of("text", "Starting payment")),
                        List.of()
                )
        );

        // Create error evidence
        TestError testError = testErrorRepository.save(
                new TestError(
                        testAttempt,
                        0,
                        "Expected Payment Successful but received Payment Failed",
                        "at sample.spec.ts:28:18",
                        "sample.spec.ts",
                        28,
                        18,
                        "expect(message).toBe('Payment Successful')"
                )
        );

        // Create attachment metadata
        TestAttachment testAttachment =
                testAttachmentRepository.save(
                        new TestAttachment(
                                testAttempt,
                                "screenshot",
                                "image/png",
                                "test-results/test-failed-1.png"
                        )
                );

        entityManager.flush();
        entityManager.clear();

        // Act: Retrieve data from PostgreSQL

        TestRun savedRun = testRunRepository
                .findById(testRun.getId())
                .orElseThrow();

        List<TestCaseResult> savedCases =
                testCaseResultRepository
                        .findByTestRun_Id(savedRun.getId());

        List<TestAttempt> savedAttempts =
                testAttemptRepository
                        .findByTestCaseResult_IdOrderByRetryNumberAsc(
                                testCaseResult.getId()
                        );

        List<TestError> savedErrors =
                testErrorRepository
                        .findByTestAttempt_IdOrderByErrorIndexAsc(
                                testAttempt.getId()
                        );

        List<TestAttachment> savedAttachments =
                testAttachmentRepository
                        .findByTestAttempt_Id(testAttempt.getId());

        // Assert: Verify test run

        assertThat(savedRun.getProject().getId())
                .isEqualTo(project.getId());

        assertThat(savedRun.getDurationMs())
                .isEqualTo(2000L);

        assertThat(savedRun.getConfiguration())
                .containsEntry("workers", 1)
                .containsEntry("retries", 0);

        // Verify test case result

        assertThat(savedCases).hasSize(1);

        assertThat(savedCases.getFirst().getId())
                .isEqualTo(testCaseResult.getId());

        assertThat(savedCases.getFirst().getOutcome())
                .isEqualTo("unexpected");

        assertThat(savedCases.getFirst().getSuitePath())
                .containsExactly("Banking Application", "Payments");

        // Verify test attempt

        assertThat(savedAttempts).hasSize(1);

        assertThat(savedAttempts.getFirst().getStatus())
                .isEqualTo("failed");

        assertThat(savedAttempts.getFirst().getRetryNumber())
                .isZero();

        assertThat(savedAttempts.getFirst().getStdout())
                .containsExactly(
                        Map.of("text", "Starting payment")
                );

        // Verify stored error

        assertThat(savedErrors).hasSize(1);

        assertThat(savedErrors.getFirst().getId())
                .isEqualTo(testError.getId());

        assertThat(savedErrors.getFirst().getMessage())
                .isEqualTo(
                        "Expected Payment Successful but received Payment Failed"
                );

        // Verify stored attachment

        assertThat(savedAttachments).hasSize(1);

        assertThat(savedAttachments.getFirst().getId())
                .isEqualTo(testAttachment.getId());

        assertThat(savedAttachments.getFirst().getContentType())
                .isEqualTo("image/png");
    }
}
