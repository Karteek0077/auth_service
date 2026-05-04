package com.banking.auth_service.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.banking.auth_service.dto.AuthResponse;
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
	
	@PostMapping("loginjwt")
	public ResponseEntity<AuthResponse> loginjwt(@RequestBody LoginRequest request){
		return ResponseEntity.ok(service.loginjwt(request));	
	}
	
	@GetMapping("/test")
	public ResponseEntity<String> test() {
	    return ResponseEntity.ok("You are authenticated! JWT is working!");
	}
}
