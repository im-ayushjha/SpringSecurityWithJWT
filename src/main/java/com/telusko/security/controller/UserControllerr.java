package com.telusko.security.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.telusko.security.entity.Users;
import com.telusko.security.service.UserRegisterService;

@RestController
public class UserControllerr {
	
	@Autowired
	private UserRegisterService ser;
	
	private BCryptPasswordEncoder encoder=new BCryptPasswordEncoder(10);
	
	@PostMapping("/register")
	public Users register(@RequestBody Users user) {
		user.setPassword(encoder.encode(user.getPassword()));
		return ser.register(user);
	}
}
