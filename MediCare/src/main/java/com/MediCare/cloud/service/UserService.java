package com.MediCare.cloud.service;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.MediCare.cloud.Pojos.User;
import com.MediCare.cloud.Repo.UserRepo;

@Service
public class UserService {

	@Autowired
	private UserRepo userRepo;

	private PasswordEncoder passwordEncoder;

	public User register(User user) {
		user.setPassword(passwordEncoder.encode(user.getPassword()));
		user.setRole("USER");
		return userRepo.save(user);
	}

	public Optional<User> findByUsername(String username) {
		return userRepo.findByUsername(username);
	}
}
