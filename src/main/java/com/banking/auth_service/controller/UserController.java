package com.banking.auth_service.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.banking.auth_service.dto.LoginRequest;
import com.banking.auth_service.dto.RegisterRequest;
import com.banking.auth_service.service.UserService;

@RestController
@RequestMapping("api/auth")
public class UserController {
	
	@Autowired
	private UserService service;
	
	@PostMapping("/register")
	public ResponseEntity<?> register(@RequestBody RegisterRequest request ){
		return ResponseEntity.ok(service.register(request));
	}
	
	@PostMapping("login")
	public ResponseEntity<?> login(@RequestBody LoginRequest request ){
		return ResponseEntity.ok(service.login(request));
	}

}
