package com.testpilotai.backend.execution.entity;

import java.util.UUID;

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
@Table(name = "test_attachments")
public class TestAttachment {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "test_attempt_id", nullable = false)
    private TestAttempt testAttempt;

    @Column(name = "name", nullable = false,
            columnDefinition = "text")
    private String name;

    @Column(name = "content_type", columnDefinition = "text")
    private String contentType;

    @Column(name = "reference_path", columnDefinition = "text")
    private String referencePath;

    protected TestAttachment() {
    }

    public TestAttachment(
            TestAttempt testAttempt,
            String name,
            String contentType,
            String referencePath) {

        this.testAttempt = testAttempt;
        this.name = name;
        this.contentType = contentType;
        this.referencePath = referencePath;
    }

    public UUID getId() {
        return id;
    }

    public TestAttempt getTestAttempt() {
        return testAttempt;
    }

    public String getName() {
        return name;
    }

    public String getContentType() {
        return contentType;
    }

    public String getReferencePath() {
        return referencePath;
    }
}