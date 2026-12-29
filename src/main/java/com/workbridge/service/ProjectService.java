package com.workbridge.service;

import java.util.List;

import com.workbridge.dtos.ProjectReq;
import com.workbridge.dtos.ProjectResp;

public interface ProjectService {

	 String createProject(Long userId, ProjectReq request);
	 
	 List<ProjectResp> getMyProjects(Long clientId);

	    List<ProjectResp> getOpenProjects(Long freelancerId);
	    ProjectResp getProjectById(Long projectId);
}
