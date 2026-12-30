
package com.workbridge.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.workbridge.dtos.ProposalReq;
import com.workbridge.dtos.ProposalResp;
import com.workbridge.service.ProposalService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/proposals")
@RequiredArgsConstructor
public class ProposalController {

    private final ProposalService proposalService;

    //Submit Proposal
    @PostMapping("/{projectId}/freelancer/{freelancerId}")
    public ResponseEntity<String> submitProposal(
            @PathVariable Long projectId,
            @PathVariable Long freelancerId,
            @RequestBody @Valid ProposalReq request) {

        return ResponseEntity.ok(
                proposalService.submitProposal(projectId, freelancerId, request)
        );
    }

    //Get All Proposals for a Project
    @GetMapping("/project/{projectId}/client/{clientId}")
    public ResponseEntity<List<ProposalResp>> getProjectProposals(
            @PathVariable Long projectId,
            @PathVariable Long clientId) {

        return ResponseEntity.ok(
                proposalService.getProjectProposals(projectId, clientId)
        );
    }

    //Get All Proposals Submitted by a freelancer
    @GetMapping("/freelancer/{freelancerId}")
    public ResponseEntity<List<ProposalResp>> getFreelancerProposals(
            @PathVariable Long freelancerId) {

        return ResponseEntity.ok(
                proposalService.getFreelancerProposals(freelancerId)
        );
    }

    //Accept Proposal
    @PatchMapping("/{proposalId}/accept/client/{clientId}")
    public ResponseEntity<String> acceptProposal(
            @PathVariable Long proposalId,
            @PathVariable Long clientId) {

        return ResponseEntity.ok(
                proposalService.acceptProposal(proposalId, clientId)
        );
    }

    //Reject Proposal
    @PatchMapping("/{proposalId}/reject/client/{clientId}")
    public ResponseEntity<String> rejectProposal(
            @PathVariable Long proposalId,
            @PathVariable Long clientId) {

        return ResponseEntity.ok(
                proposalService.rejectProposal(proposalId, clientId)
        );
    }

    //Withdraw Proposal
    @PatchMapping("/{proposalId}/withdraw/freelancer/{freelancerId}")
    public ResponseEntity<String> withdrawProposal(
            @PathVariable Long proposalId,
            @PathVariable Long freelancerId) {

        return ResponseEntity.ok(
                proposalService.withdrawProposal(proposalId, freelancerId)
        );
    }
}
