package com.banking.auth_service.dto;

import com.banking.auth_service.enums.Role;

public class RegisterRequest {
	
	private String userName;
	private String password;
	private Role role;
	
	public RegisterRequest() {
	}

	public String getUserName() {
		return userName;
	}

	public void setUserName(String userName) {
		this.userName = userName;
	}

	public String getPassword() {
		return password;
	}

	public void setPassword(String password) {
		this.password = password;
	}

	public Role getRole() {
		return role;
	}

	public void setRole(Role role) {
		this.role = role;
	}

	
	

}
