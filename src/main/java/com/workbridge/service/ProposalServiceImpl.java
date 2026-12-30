package com.workbridge.service;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.workbridge.dtos.ProposalReq;
import com.workbridge.dtos.ProposalResp;
import com.workbridge.entities.AccountStatus;
import com.workbridge.entities.Project;
import com.workbridge.entities.ProjectStatus;
import com.workbridge.entities.Proposal;
import com.workbridge.entities.ProposalStatus;
import com.workbridge.entities.Role;
import com.workbridge.entities.User;
import com.workbridge.exception.GeneralException;
import com.workbridge.repository.ProjectRepository;
import com.workbridge.repository.ProposalRepository;
import com.workbridge.repository.UserRepository;

import lombok.RequiredArgsConstructor;
@Service
@Transactional
@RequiredArgsConstructor
public class ProposalServiceImpl implements ProposalService {
	
	private final ProposalRepository proposalRepo;
    private final ProjectRepository projectRepo;
    private final UserRepository userRepo;

    @Override
    public String submitProposal(
            Long projectId,
            Long freelancerId,
            ProposalReq request) {

       
        Project project = projectRepo.findById(projectId)
                .orElseThrow(() ->
                    new GeneralException("Project not found"));

        User freelancer = userRepo.findById(freelancerId)
                .orElseThrow(() ->
                    new GeneralException("Freelancer not found"));

        if (freelancer.getRole() != Role.FREELANCER) {
            throw new GeneralException(
                    "Only freelancers can submit proposals");
        }

        if (freelancer.getAccountStatus() != AccountStatus.ACTIVE) {
            throw new GeneralException(
                    "Blocked freelancer cannot submit proposals");
        }

        if (project.getStatus() != ProjectStatus.OPEN) {
            throw new GeneralException(
                    "Proposals can only be submitted for open projects");
        }

        if (proposalRepo.existsByProjectIdAndFreelancerId(
                projectId, freelancerId)) {

            throw new GeneralException(
                    "You have already submitted a proposal for this project");
        }

       
        Proposal proposal = new Proposal();

        proposal.setProject(project);
        proposal.setFreelancer(freelancer);
        proposal.setProposedAmount(request.proposedAmount());
        proposal.setEstimatedDays(request.estimatedDays());
        proposal.setCoverLetter(request.coverLetter());
        proposal.setStatus(ProposalStatus.PENDING);

        proposalRepo.save(proposal);

        return "Proposal submitted successfully!";
    }

    @Override
    @Transactional(readOnly = true)
    public List<ProposalResp> getProjectProposals(Long projectId, Long clientId) {

        
        User client = userRepo.findById(clientId)
                .orElseThrow(() ->
                    new GeneralException("Client not found"));

       
        if (client.getRole() != Role.CLIENT) {
            throw new GeneralException(
                    "Only clients can view project proposals");
        }

        
        if (client.getAccountStatus() != AccountStatus.ACTIVE) {
            throw new GeneralException(
                    "Blocked client cannot view proposals");
        }

        
        Project project = projectRepo.findById(projectId)
                .orElseThrow(() ->
                    new GeneralException("Project not found"));

        
        if (!project.getClient().getId().equals(clientId)) {
            throw new GeneralException(
                    "You are not the owner of this project");
        }

        
        List<Proposal> proposals =
                proposalRepo.findByProjectId(projectId);

        
        return proposals.stream()
                .map(this::convertToResponse)
                .toList();
    }

	@Override
	public List<ProposalResp> getFreelancerProposals(Long freelancerId) {
		
	    User freelancer = userRepo.findById(freelancerId)
	            .orElseThrow(() ->
	                new GeneralException("Freelancer not found"));

	    if (freelancer.getRole() != Role.FREELANCER) {
	        throw new GeneralException(
	                "Only freelancers can view their proposals");
	    }
	    if (freelancer.getAccountStatus() != AccountStatus.ACTIVE) {
	        throw new GeneralException(
	                "Blocked freelancer cannot view their proposals");
	    }

	    
	    List<Proposal> proposals =
	            proposalRepo.findByFreelancerId(freelancerId);

	    
	    return proposals.stream()
	            .map(this::convertToResponse)
	            .toList();
	}

	@Override
	public String acceptProposal(Long proposalId, Long clientId) {

	    User client = userRepo.findById(clientId)
	            .orElseThrow(() ->
	                new GeneralException("Client not found"));

	   
	    if (client.getRole() != Role.CLIENT) {
	        throw new GeneralException(
	                "Only clients can accept proposals");
	    }

	   
	    if (client.getAccountStatus() != AccountStatus.ACTIVE) {
	        throw new GeneralException(
	                "Blocked client cannot accept proposals");
	    }

	    
	    Proposal proposal = proposalRepo.findById(proposalId)
	            .orElseThrow(() ->
	                new GeneralException("Proposal not found"));

	    Project project = proposal.getProject();

	    // Check project ownership
	    if (!project.getClient().getId().equals(clientId)) {
	        throw new GeneralException(
	                "You are not the owner of this project");
	    }

	    // Check proposal status
	    if (proposal.getStatus() != ProposalStatus.PENDING) {
	        throw new GeneralException(
	                "Only pending proposals can be accepted");
	    }

	    //Check project status
	    if (project.getStatus() != ProjectStatus.OPEN) {
	        throw new GeneralException(
	                "This project is no longer open");
	    }

	    //Accept proposal
	    proposal.setStatus(ProposalStatus.ACCEPTED);

	    // Assign freelancer to project
	    project.setAssignedFreelancer(proposal.getFreelancer());

	    //Update project status
	    project.setStatus(ProjectStatus.IN_PROGRESS);

	    //Reject other pending proposals
	    List<Proposal> otherProposals =
	            proposalRepo.findByProjectId(project.getId());

	    for (Proposal other : otherProposals) {

	        if (!other.getId().equals(proposalId)
	                && other.getStatus() == ProposalStatus.PENDING) {

	            other.setStatus(ProposalStatus.REJECTED);
	        }
	    }

	    return "Proposal accepted successfully!";
	}

	@Override
	public String rejectProposal(Long proposalId, Long clientId) {

	   
	    User client = userRepo.findById(clientId)
	            .orElseThrow(() ->
	                new GeneralException("Client not found"));

	   
	    if (client.getRole() != Role.CLIENT) {
	        throw new GeneralException(
	                "Only clients can reject proposals");
	    }

	   
	    if (client.getAccountStatus() != AccountStatus.ACTIVE) {
	        throw new GeneralException(
	                "Blocked client cannot reject proposals");
	    }

	    
	    Proposal proposal = proposalRepo.findById(proposalId)
	            .orElseThrow(() ->
	                new GeneralException("Proposal not found"));

	    
	    if (!proposal.getProject().getClient().getId().equals(clientId)) {
	        throw new GeneralException(
	                "You are not the owner of this project");
	    }

	    
	    if (proposal.getStatus() != ProposalStatus.PENDING) {
	        throw new GeneralException(
	                "Only pending proposals can be rejected");
	    }

	    //  Update proposal status
	    proposal.setStatus(ProposalStatus.REJECTED);

	    return "Proposal rejected successfully!";
	}

	@Override
	public String withdrawProposal(Long proposalId, Long freelancerId) {

	    
	    User freelancer = userRepo.findById(freelancerId)
	            .orElseThrow(() ->
	                new GeneralException("Freelancer not found"));

	   
	    if (freelancer.getRole() != Role.FREELANCER) {
	        throw new GeneralException(
	                "Only freelancers can withdraw proposals");
	    }

	    
	    if (freelancer.getAccountStatus() != AccountStatus.ACTIVE) {
	        throw new GeneralException(
	                "Blocked freelancer cannot withdraw proposals");
	    }

	    
	    Proposal proposal = proposalRepo.findById(proposalId)
	            .orElseThrow(() ->
	                new GeneralException("Proposal not found"));

	    
	    if (!proposal.getFreelancer().getId().equals(freelancerId)) {
	        throw new GeneralException(
	                "You are not the owner of this proposal");
	    }

	   
	    if (proposal.getStatus() != ProposalStatus.PENDING) {
	        throw new GeneralException(
	                "Only pending proposals can be withdrawn");
	    }

	    // Update proposal status
	    proposal.setStatus(ProposalStatus.WITHDRAWN);

	    return "Proposal withdrawn successfully!";
	}
	private ProposalResp convertToResponse(Proposal proposal) {

	    return new ProposalResp(
	            proposal.getId(),
	            proposal.getProject().getId(),
	            proposal.getProject().getTitle(),
	            proposal.getFreelancer().getId(),
	            proposal.getFreelancer().getFullName(),
	            proposal.getProposedAmount(),
	            proposal.getEstimatedDays(),
	            proposal.getCoverLetter(),
	            proposal.getStatus(),
	            proposal.getCreatedAt()
	    );
	}

}
