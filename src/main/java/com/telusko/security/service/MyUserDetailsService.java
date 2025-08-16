package com.telusko.security.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.telusko.security.entity.MyUserDetails;
import com.telusko.security.entity.Users;
import com.telusko.security.repo.UserRepo;

@Service
public class MyUserDetailsService implements UserDetailsService{
	
	@Autowired
	UserRepo repo;

	@Override
	public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
		// TODO Auto-generated method stub
		Users user=repo.findByUsername(username);
		if(user==null) {
			System.out.println(username);
			System.out.println("User Not Found");
			throw new UsernameNotFoundException("User not found");
		}
		return new MyUserDetails(user);
	}
	
}
