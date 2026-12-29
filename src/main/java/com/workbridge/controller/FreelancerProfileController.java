package com.workbridge.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.workbridge.dtos.FreelancerProfileReq;
import com.workbridge.service.FreelancerProfileService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/freelancer-profiles")
@RequiredArgsConstructor
public class FreelancerProfileController {

	  private final FreelancerProfileService freelancerProfileService;

	 @PostMapping("/{userId}")
	    public ResponseEntity<String> createProfile(
	            @PathVariable Long userId,
	            @RequestBody @Valid FreelancerProfileReq request) {

	        return ResponseEntity.ok(
	                freelancerProfileService.createProfile(userId, request));
	    }
}
