package com.workbridge.service;

import java.util.List;

import com.workbridge.dtos.ProposalReq;
import com.workbridge.dtos.ProposalResp;

public interface ProposalService {
	
	  String submitProposal(Long projectId, Long freelancerId, ProposalReq request);

	    List<ProposalResp> getProjectProposals(Long projectId, Long clientId);

	    List<ProposalResp> getFreelancerProposals(Long freelancerId);

	    String acceptProposal(Long proposalId, Long clientId);

	    String rejectProposal(Long proposalId, Long clientId);

	    String withdrawProposal(Long proposalId, Long freelancerId);
}
