package com.workbridge.service;

import com.workbridge.dtos.AuthReq;
import com.workbridge.dtos.AuthResp;
import com.workbridge.dtos.RegisterReq;

public interface UserService {

	String encryptPasswords();
	AuthResp signIn(AuthReq request);
	String registerUser(RegisterReq request);
}
