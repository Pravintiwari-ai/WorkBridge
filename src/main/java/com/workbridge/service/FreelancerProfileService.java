package com.workbridge.service;

import com.workbridge.dtos.FreelancerProfileReq;

public interface FreelancerProfileService {

	String createProfile(Long userId, FreelancerProfileReq request);
}
