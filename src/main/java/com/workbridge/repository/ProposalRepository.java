package com.workbridge.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.workbridge.entities.Proposal;

public interface ProposalRepository extends JpaRepository<Proposal,Long> {

}
