
package com.workbridge.service;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.workbridge.dtos.ProjectReq;
import com.workbridge.dtos.ProjectResp;
import com.workbridge.entities.AccountStatus;
import com.workbridge.entities.Project;
import com.workbridge.entities.ProjectStatus;
import com.workbridge.entities.Role;
import com.workbridge.entities.User;
import com.workbridge.exception.GeneralException;
import com.workbridge.repository.ProjectRepository;
import com.workbridge.repository.UserRepository;

import lombok.RequiredArgsConstructor;

@Service
@Transactional
@RequiredArgsConstructor
public class ProjectServiceImpl implements ProjectService {

    private final ProjectRepository projectRepo;
    private final UserRepository userRepo;

    @Override
    public String createProject(Long userId, ProjectReq request) {

        User client = userRepo.findById(userId)
                .orElseThrow(() -> new GeneralException("User not found"));

        if (client.getRole() != Role.CLIENT) {
            throw new GeneralException("Only clients can create projects");
        }

        if (client.getAccountStatus() != AccountStatus.ACTIVE) {
            throw new GeneralException("Blocked user cannot create projects");
        }

        Project project = new Project();

        project.setClient(client);
        project.setTitle(request.title());
        project.setDescription(request.description());
        project.setBudget(request.budget());
        project.setStatus(ProjectStatus.OPEN);

        projectRepo.save(project);

        return "Project created successfully!";
    }

	@Override
	public List<ProjectResp> getMyProjects(Long clientId) {

	    User client = userRepo.findById(clientId)
	            .orElseThrow(() -> new GeneralException("User not found"));

	    if (client.getRole() != Role.CLIENT) {
	        throw new GeneralException("Only clients can view their projects");
	    }

	    if (client.getAccountStatus() != AccountStatus.ACTIVE) {
	        throw new GeneralException("Blocked user cannot view projects");
	    }

	    return projectRepo.findByClientId(clientId)
	            .stream()
	            .map(this::convertToResponse)
	            .toList();
	}

	@Override
	public List<ProjectResp> getOpenProjects(Long freelancerId) {
		 User freelancer = userRepo.findById(freelancerId)
		            .orElseThrow(() -> new GeneralException("User not found"));

		    if (freelancer.getRole() != Role.FREELANCER) {
		        throw new GeneralException("Only freelancers can view open projects");
		    }

		    if (freelancer.getAccountStatus() != AccountStatus.ACTIVE) {
		        throw new GeneralException("Blocked user cannot view projects");
		    }

		    return projectRepo.findByStatus(ProjectStatus.OPEN)
		            .stream()
		            .map(this::convertToResponse)
		            .toList();
	}
	private ProjectResp convertToResponse(Project project) {

	    return new ProjectResp(
	            project.getId(),
	            project.getTitle(),
	            project.getDescription(),
	            project.getBudget(),
	            project.getStatus(),
	            project.getClient().getFullName(),
	            project.getCreatedAt()
	    );
}

	@Override
	public ProjectResp getProjectById(Long projectId) {

	    Project project = projectRepo.findById(projectId)
	            .orElseThrow(() -> new GeneralException("Project not found"));

	    return convertToResponse(project);
	}}

