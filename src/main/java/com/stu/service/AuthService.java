package com.stu.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.stu.dto.AuthRequest;
import com.stu.dto.AuthResponse;
import com.stu.dto.RegisterRequest;
import com.stu.model.User;
import com.stu.repository.UserRepository;
import com.stu.security.JwtUtils;

@Service
public class AuthService 
{
	@Autowired
	private UserRepository userRepository;


	@Autowired
	private PasswordEncoder passwordEncoder;


	@Autowired
	private AuthenticationManager authenticationManager;


	@Autowired
	private JwtUtils jwtUtils;
	
	public AuthResponse login(AuthRequest request) 
	{
		authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(request.getUsername(), request.getPassword()));
		String token = jwtUtils.generateToken(request.getUsername());
		return new AuthResponse(token);
	}
	
	public void register(RegisterRequest request) {
		if (userRepository.existsByUsername(request.getUsername())) 
		{
		throw new RuntimeException("Username already exists");
		}
		User user = User.builder()
		.username(request.getUsername())
		.password(passwordEncoder.encode(request.getPassword()))
		.role(request.getRole())
		.build();
		userRepository.save(user);
		}
}
