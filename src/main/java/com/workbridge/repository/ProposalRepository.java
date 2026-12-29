package com.workbridge.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.workbridge.entities.Proposal;

public interface ProposalRepository extends JpaRepository<Proposal,Long> {
	
	 List<Proposal> findByProjectId(Long projectId);

	    List<Proposal> findByFreelancerId(Long freelancerId);

	    boolean existsByProjectIdAndFreelancerId(Long projectId, Long freelancerId);
}
