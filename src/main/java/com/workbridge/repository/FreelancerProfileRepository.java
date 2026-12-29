package com.workbridge.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.workbridge.entities.FreelancerProfile;

public interface FreelancerProfileRepository extends JpaRepository<FreelancerProfile, Long>{

	boolean existsByUserId(Long userId);
}
