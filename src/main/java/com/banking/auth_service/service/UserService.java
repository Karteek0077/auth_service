package com.banking.auth_service.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.banking.auth_service.dto.AuthResponse;
import com.banking.auth_service.dto.LoginRequest;
import com.banking.auth_service.dto.RegisterRequest;
import com.banking.auth_service.entity.User;
import com.banking.auth_service.enums.Role;
import com.banking.auth_service.exception.InvalidPasswordException;
import com.banking.auth_service.exception.InvalidRoleException;
import com.banking.auth_service.exception.UserAlreadyExistsException;
import com.banking.auth_service.exception.UserNotFoundException;
import com.banking.auth_service.jwt.JwtUtil;
import com.banking.auth_service.repository.UserRepository;

import jakarta.transaction.Transactional;

@Service
public class UserService {
	
	@Autowired
	private UserRepository repository;
	
	@Autowired
	private PasswordEncoder encoder;
	
	@Autowired
	private JwtUtil jwtUtil;
	

	@Transactional
	public String register(RegisterRequest request) {
		
		if(repository.findByUserName(request.getUserName()).isPresent()) {
			throw new UserAlreadyExistsException("User already exists: "+request.getUserName());
		}
		
		if(request.getRole()==null) {
			throw new InvalidRoleException("Role require to register");
		}
		try {
			Role.valueOf(request.getRole().toString());
		}catch (IllegalArgumentException e) {
			throw new InvalidRoleException("Role require to register");
		}
		User user=new User();
		user.setUserName(request.getUserName());
		user.setPassword(encoder.encode(request.getPassword()));
		user.setRole(request.getRole());
		repository.save(user);
		return "User Register Successfully! Username :"+request.getUserName()+" Role: "+request.getRole();
	}

	public String login(LoginRequest request) {
		
		if(request.getUserName()==null || request.getPassword().isEmpty()) {
			throw new UserNotFoundException("username not found with username: "+request.getUserName());
		}
		
		User user=repository.findByUserName(request.getUserName()).orElseThrow(()->
		new UserNotFoundException("username not found with username: "+request.getUserName()));
		
		if(!encoder.matches(request.getPassword(),user.getPassword())) {
			throw new InvalidPasswordException("incorrect creditials for Username: "+user.getUserName());
		}
	
		return "Login successful! Welcome " + user.getUserName()
        + " Role: " + user.getRole();
	}

	public AuthResponse loginjwt(LoginRequest loginRequest) {
		
		if(loginRequest.getUserName()==null || loginRequest.getUserName().isEmpty()) {
			throw new UserNotFoundException("Username not found with: "+loginRequest.getUserName());
		}
		
		User user=repository.findByUserName(loginRequest.getUserName()).orElseThrow(()->
		new UserNotFoundException("Username not found with: "+loginRequest.getUserName()));
		
		if(!encoder.matches(loginRequest.getPassword(),user.getPassword())) {
			throw new InvalidPasswordException("incorrect creditials for Username: "+user.getUserName());
		}
	
		String token=jwtUtil.generateToken(user.getUserName(), 
				user.getRole().toString());
		return new AuthResponse(token,user.getUserName(),user.getRole().toString());
		
	}
	
	

}
