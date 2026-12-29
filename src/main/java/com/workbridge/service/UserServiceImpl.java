package com.workbridge.service;

import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.workbridge.dtos.AuthReq;
import com.workbridge.dtos.AuthResp;
import com.workbridge.dtos.RegisterReq;
import com.workbridge.entities.AccountStatus;
import com.workbridge.entities.Role;
import com.workbridge.entities.User;
import com.workbridge.exception.AdminException;
import com.workbridge.exception.EmailAlreadyExistsException;
import com.workbridge.repository.UserRepository;
import com.workbridge.security.CustomUserDetails;
import com.workbridge.security.JwtUtils;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
@Service
@Transactional
@RequiredArgsConstructor
@Slf4j
public class UserServiceImpl implements UserService {
	private final UserRepository repo;
	private final PasswordEncoder encoder;
	//Spring security supplied AuthenticationManager
	private final AuthenticationManager authManager;
	private final JwtUtils jwtUtils;
	@Override
	public String encryptPasswords() {
		repo.findAll().
		forEach(user -> 
		user.setPasswordHash(encoder.encode(user.getPasswordHash())));
		return "password encrypted !!!";
	}
	@Override
	public AuthResp signIn(AuthReq request) {
		// 1. create object of UsernamePasswordAuthenticationToken(String principal(username|email), String credentials(password) to store incoming user details
				UsernamePasswordAuthenticationToken authToken=new UsernamePasswordAuthenticationToken(request.email(), request.password());
				log.info("Before calling authenticate {}",authToken.isAuthenticated());//f
				//2. Invoke AuthenticationManager's authenticate(authToken)
				Authentication authenticationResp = authManager.authenticate(authToken);
				log.info("After calling authenticate {} {}",authenticationResp.isAuthenticated(),authenticationResp.getPrincipal());//t , toString of CustomUserDetails
				CustomUserDetails userDetails=(CustomUserDetails) authenticationResp.getPrincipal();
				return new AuthResp(jwtUtils.generateJwt(userDetails.getDetails()), "Successful authentication!");
	}
	@Override
	public String registerUser(RegisterReq request) {
		if (repo.findByEmail(request.email()).isPresent()) {
	        throw new EmailAlreadyExistsException("Email already registered!");
	    }
		 if (request.role() == Role.ADMIN) {
		        throw new AdminException("Admin registration is not allowed!");
		    }
		 User user = new User();
		 user.setFullName(request.fullName());
		    user.setEmail(request.email());
		    user.setPasswordHash(encoder.encode(request.password()));
		    user.setRole(request.role());
		    user.setAccountStatus(AccountStatus.ACTIVE);
		    repo.save(user);

		    return "User registered successfully!";
	}

}
