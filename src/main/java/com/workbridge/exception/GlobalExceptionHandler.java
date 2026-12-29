package com.workbridge.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
@RestControllerAdvice
public class GlobalExceptionHandler {

	  @ExceptionHandler(EmailAlreadyExistsException.class)
	    public ResponseEntity<String> handleEmailAlreadyExists(
	            EmailAlreadyExistsException ex) {

	        return ResponseEntity
	                .status(HttpStatus.CONFLICT)
	                .body(ex.getMessage());
	    }
	  
	  @ExceptionHandler(AdminException.class)
	  public ResponseEntity<String> handleAdminRegistrationNotAllowed(
			  AdminException ex) {

	      return ResponseEntity
	              .status(HttpStatus.FORBIDDEN)
	              .body(ex.getMessage());
	  }
	  
	  @ExceptionHandler(GeneralException.class)
	    public ResponseEntity<String> handleGeneralException(GeneralException ex) {

	        return ResponseEntity
	                .status(HttpStatus.BAD_REQUEST)
	                .body(ex.getMessage());
	    }
}
