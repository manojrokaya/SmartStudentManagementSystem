package com.stu.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.stu.dto.AuthRequest;
import com.stu.dto.AuthResponse;
import com.stu.dto.RegisterRequest;
import com.stu.service.AuthService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/auth")
public class AuthController 
{
	@Autowired
	private AuthService authService;


	@PostMapping("/login")
	public ResponseEntity<AuthResponse> login(@RequestBody @Valid AuthRequest request) 
	{
		AuthResponse response = authService.login(request);
		return ResponseEntity.ok(response);
	}


	@PostMapping("/register")
	public ResponseEntity<String> register(@RequestBody @Valid RegisterRequest request) 
	{
		authService.register(request);
		return ResponseEntity.ok("User registered");
	}

}
