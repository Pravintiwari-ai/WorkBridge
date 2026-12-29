
package com.workbridge.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.workbridge.dtos.ProjectReq;
import com.workbridge.dtos.ProjectResp;
import com.workbridge.service.ProjectService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/projects")
@RequiredArgsConstructor
public class ProjectController {

    private final ProjectService projectService;

    @PostMapping("/{userId}")
    public ResponseEntity<String> createProject(
            @PathVariable Long userId,
            @RequestBody @Valid ProjectReq request) {

        return ResponseEntity.ok(
                projectService.createProject(userId, request));
    }
    @GetMapping("/client/{clientId}")
    public ResponseEntity<List<ProjectResp>> getMyProjects(
            @PathVariable Long clientId) {

        return ResponseEntity.ok(
                projectService.getMyProjects(clientId));
    }
    @GetMapping("/open/{freelancerId}")
    public ResponseEntity<List<ProjectResp>> getOpenProjects(
            @PathVariable Long freelancerId) {

        return ResponseEntity.ok(
                projectService.getOpenProjects(freelancerId));
    }
    @GetMapping("/{projectId}")
    public ResponseEntity<ProjectResp> getProjectById(
            @PathVariable Long projectId) {

        return ResponseEntity.ok(
                projectService.getProjectById(projectId));
    }
    
}
