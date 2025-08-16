package com.telusko.security.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.telusko.security.entity.Users;

@Repository
public interface UserRepo extends JpaRepository<Users, Integer>{
	Users findByUsername(String username);
}
