package com.banking.auth_service.configuration;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

import com.banking.auth_service.jwt.JwtFilter;

@Configuration
@EnableWebSecurity
public class SecurityConfig {
	
	@Autowired
	private JwtFilter filter;

	@Bean
	public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
		
		http.csrf(csrf->csrf.disable()).authorizeHttpRequests(auth-> auth
				.requestMatchers("/api/auth/register").permitAll() 
	            .requestMatchers("/api/auth/login").permitAll()
	            .requestMatchers("/api/auth/loginjwt").permitAll()
				.anyRequest().authenticated())
		.sessionManagement(s->s.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
		.addFilterBefore(filter, UsernamePasswordAuthenticationFilter.class);
		return http.build();	
	}
	
	@Bean
	public PasswordEncoder encoder(){
		return new BCryptPasswordEncoder();
	}
}
