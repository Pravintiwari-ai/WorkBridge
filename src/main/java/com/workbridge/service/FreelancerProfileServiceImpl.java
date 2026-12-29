package com.workbridge.service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.workbridge.dtos.FreelancerProfileReq;
import com.workbridge.entities.AccountStatus;
import com.workbridge.entities.FreelancerProfile;
import com.workbridge.entities.Role;
import com.workbridge.entities.User;
import com.workbridge.exception.GeneralException;
import com.workbridge.repository.FreelancerProfileRepository;
import com.workbridge.repository.UserRepository;

import lombok.RequiredArgsConstructor;

@Service
@Transactional
@RequiredArgsConstructor
public class FreelancerProfileServiceImpl implements FreelancerProfileService {

    private final FreelancerProfileRepository profileRepo;
    private final UserRepository userRepo;

    @Override
    public String createProfile(Long userId, FreelancerProfileReq request) {

        User user = userRepo.findById(userId)
                .orElseThrow(() -> new GeneralException("User not found"));

     
        if (user.getRole() != Role.FREELANCER) {
            throw new GeneralException("Only freelancers can create profiles");
        }

       
        if (user.getAccountStatus() != AccountStatus.ACTIVE) {
            throw new GeneralException("Blocked user cannot create profile");
        }

        
        if (profileRepo.existsByUserId(userId)) {
            throw new GeneralException("Freelancer profile already exists");
        }

       
        FreelancerProfile profile = new FreelancerProfile();

        profile.setUser(user);
        profile.setSkills(request.skills());
        profile.setExperienceYears(request.experienceYears());
        profile.setBio(request.bio());
        profile.setPortfolioUrl(request.portfolioUrl());

       
        profileRepo.save(profile);

        return "Freelancer profile created successfully!";
    }
}