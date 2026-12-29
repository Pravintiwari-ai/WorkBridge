package com.workbridge.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.workbridge.entities.Project;
import com.workbridge.entities.ProjectStatus;

public interface ProjectRepository extends JpaRepository<Project,Long>{

	List<Project> findByClientId(Long clientId);

	List<Project> findByStatus(ProjectStatus status);
}
