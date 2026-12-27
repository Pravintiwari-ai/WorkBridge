package com.workbridge.service;

import com.workbridge.dtos.AuthReq;
import com.workbridge.dtos.AuthResp;

public interface UserService {

	String encryptPasswords();
	AuthResp signIn(AuthReq request);
}
