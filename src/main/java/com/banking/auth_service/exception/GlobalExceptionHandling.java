package com.banking.auth_service.exception;

import java.time.LocalDateTime;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandling {

	@ExceptionHandler(UserAlreadyExistsException.class)
	public ResponseEntity<ErrorResponse> handleUserAlreadyExistException(UserAlreadyExistsException exception){
		ErrorResponse errorResponse=new ErrorResponse(
				HttpStatus.CONFLICT.value(),
				exception.getMessage(),
				LocalDateTime.now());
		
		return new ResponseEntity<ErrorResponse>(errorResponse, HttpStatus.CONFLICT);
	}
	
	@ExceptionHandler(UserNotFoundException.class)
	public ResponseEntity<ErrorResponse> handleUserNotFoundException(UserNotFoundException exception){
		ErrorResponse errorResponse=new ErrorResponse(
				HttpStatus.NOT_FOUND.value(),
				exception.getMessage(),
				LocalDateTime.now());
		
		return new ResponseEntity<ErrorResponse>(errorResponse, HttpStatus.NOT_FOUND);
	}
	
	@ExceptionHandler(InvalidPasswordException.class)
	public ResponseEntity<ErrorResponse> handleInvalidPasswordException(InvalidPasswordException exception){
		ErrorResponse errorResponse=new ErrorResponse(
				HttpStatus.UNAUTHORIZED.value(),
				exception.getMessage(),
				LocalDateTime.now());
		
		return new ResponseEntity<ErrorResponse>(errorResponse, HttpStatus.UNAUTHORIZED);
	}
	@ExceptionHandler(InvalidRoleException.class)
	public ResponseEntity<ErrorResponse> handleInvalidRoleException(InvalidRoleException exception){
		ErrorResponse errorResponse=new ErrorResponse(
				HttpStatus.BAD_REQUEST.value(),
				exception.getMessage(),
				LocalDateTime.now());
		
		return new ResponseEntity<ErrorResponse>(errorResponse, HttpStatus.BAD_REQUEST);
	}
	@ExceptionHandler(HttpMessageNotReadableException.class)
	public ResponseEntity<ErrorResponse> handleHttpMessageNotReadableException(HttpMessageNotReadableException exception){
		ErrorResponse errorResponse=new ErrorResponse(
				HttpStatus.BAD_REQUEST.value(),
				"Invalid role! Valid roles are: ROLE_USER, ROLE_ADMIN", 
				LocalDateTime.now());

		return new ResponseEntity<ErrorResponse>(errorResponse, HttpStatus.BAD_REQUEST);
	}

	@ExceptionHandler(Exception.class)
	public ResponseEntity<ErrorResponse> handleAllException(Exception exception){
		ErrorResponse errorResponse=new ErrorResponse(
				HttpStatus.INTERNAL_SERVER_ERROR.value(),
				"Something went wrong: "+exception.getMessage(),
				LocalDateTime.now());

		return new ResponseEntity<ErrorResponse>(errorResponse, HttpStatus.INTERNAL_SERVER_ERROR);
	}
	
}
