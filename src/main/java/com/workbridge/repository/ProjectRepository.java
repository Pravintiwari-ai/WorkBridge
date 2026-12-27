package com.workbridge.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.workbridge.entities.Project;

public interface ProjectRepository extends JpaRepository<Project,Long>{

}
