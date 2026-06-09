package com.MediCare.cloud.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.MediCare.cloud.DTO.RegisterRequestDTO;
import com.MediCare.cloud.Pojos.User;
import com.MediCare.cloud.config.Jwtutil;
import com.MediCare.cloud.service.UserService;
import org.springframework.security.authentication.*;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/auth")
public class AuthController {
	@Autowired
	private UserService userService;
	@Autowired
	private AuthenticationManager authenticationManager;
	
	@Autowired
	private  Jwtutil jwtUtil;

	@PostMapping("/register")
	public String register(@RequestBody RegisterRequestDTO registerRequestDTO) {
		User user = new User();
		user.setUsername(registerRequestDTO.getUsername());
		user.setPassword(registerRequestDTO.getPassword());
		userService.register(user);
		return "Registered Successfully";

	}

//	@PostMapping("/login")
//	public AuthResponse login(@RequestParam String username, @RequestParam String password) {
//		Authentication auth = authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(username, password));
//
//		String token = jwtUtil.generateToken(username);
//
//		return new AuthResponse(token);
//
//	}
}
