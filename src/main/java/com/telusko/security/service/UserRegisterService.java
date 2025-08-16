package com.telusko.security.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.telusko.security.entity.Users;
import com.telusko.security.repo.UserRepo;

@Service
public class UserRegisterService {

	@Autowired
	UserRepo repo;
	
	public Users register(Users user) {
		return repo.save(user);
	}
}
