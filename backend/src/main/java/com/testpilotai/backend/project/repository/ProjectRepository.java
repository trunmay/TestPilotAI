package com.testpilotai.backend.project.repository;

import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

import com.testpilotai.backend.project.entity.Project;

public interface ProjectRepository extends JpaRepository<Project, UUID> {
    
}
