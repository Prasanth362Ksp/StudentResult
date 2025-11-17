package com.GloblaException;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import jakarta.servlet.http.HttpSession;

@RestControllerAdvice
public class GlobalException {
	
	@ExceptionHandler(AgeException.class)
	public ResponseEntity<Object> getAge(AgeException le) {
		return new  ResponseEntity<Object>(le.getMessage(),HttpStatus.ACCEPTED);
	}

}
