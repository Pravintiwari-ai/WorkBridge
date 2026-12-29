package com.workbridge.service;

import java.util.List;

import com.workbridge.dtos.ProposalReq;
import com.workbridge.dtos.ProposalResp;

public class ProposalServiceImpl implements ProposalService {

	@Override
	public String submitProposal(Long projectId, Long freelancerId, ProposalReq request) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<ProposalResp> getProjectProposals(Long projectId, Long clientId) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<ProposalResp> getFreelancerProposals(Long freelancerId) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public String acceptProposal(Long proposalId, Long clientId) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public String rejectProposal(Long proposalId, Long clientId) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public String withdrawProposal(Long proposalId, Long freelancerId) {
		// TODO Auto-generated method stub
		return null;
	}

}
