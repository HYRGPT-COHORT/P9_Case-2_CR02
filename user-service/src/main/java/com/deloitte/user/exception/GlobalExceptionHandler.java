package com.deloitte.user.exception;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import jakarta.validation.ConstraintViolation;
import jakarta.validation.ConstraintViolationException;

@RestControllerAdvice
public class GlobalExceptionHandler {

	// Handle Bean Validation errors from @Valid
	@ExceptionHandler(MethodArgumentNotValidException.class)
	public ResponseEntity<Map<String, Object>> handleValidationErrors(MethodArgumentNotValidException ex) {
		Map<String, String> errors = new HashMap<>();
		
		ex.getBindingResult().getAllErrors().forEach(error -> {
			String fieldName = ((FieldError) error).getField();
			String message = error.getDefaultMessage();
			errors.put(fieldName, message);
		});
		
		return buildErrorResponse(HttpStatus.BAD_REQUEST, "Validation Failed", errors);
	}

	// Handle Path Variable and Request Parameter validation errors
	@ExceptionHandler(ConstraintViolationException.class)
	public ResponseEntity<Map<String, Object>> handleConstraintViolation(ConstraintViolationException ex) {
		Map<String, String> errors = new HashMap<>();
		
		for (ConstraintViolation<?> violation : ex.getConstraintViolations()) {
			String propertyPath = violation.getPropertyPath().toString();
			String paramName = propertyPath.substring(propertyPath.lastIndexOf('.') + 1);
			errors.put(paramName, violation.getMessage());
		}
		
		return buildErrorResponse(HttpStatus.BAD_REQUEST, "Validation Failed", errors);
	}

	// Handle invalid JSON input
	@ExceptionHandler(HttpMessageNotReadableException.class)
	public ResponseEntity<Map<String, Object>> handleInvalidInput(HttpMessageNotReadableException ex) {
		return buildErrorResponse(HttpStatus.BAD_REQUEST, "Invalid input format. Please check your request data", null);
	}

	// Handle UserNotFoundException
	@ExceptionHandler(UserNotFoundException.class)
	public ResponseEntity<Map<String, Object>> handleUserNotFound(UserNotFoundException ex) {
		return buildErrorResponse(HttpStatus.NOT_FOUND, ex.getMessage(), null);
	}

	// Handle UserAlreadyExistsException
	@ExceptionHandler(UserAlreadyExistsException.class)
	public ResponseEntity<Map<String, Object>> handleUserAlreadyExists(UserAlreadyExistsException ex) {
		return buildErrorResponse(HttpStatus.CONFLICT, ex.getMessage(), null);
	}

	// Handle UnauthorizedAccessException
	@ExceptionHandler(UnauthorizedAccessException.class)
	public ResponseEntity<Map<String, Object>> handleUnauthorizedAccess(UnauthorizedAccessException ex) {
		return buildErrorResponse(HttpStatus.UNAUTHORIZED, ex.getMessage(), null);
	}

	// Generic exception handler (catch-all)
	@ExceptionHandler(Exception.class)
	public ResponseEntity<Map<String, Object>> handleGenericException(Exception ex) {
		return buildErrorResponse(HttpStatus.INTERNAL_SERVER_ERROR, 
			"An unexpected error occurred: " + ex.getMessage(), null);
	}

	// Helper to build error responses
	private ResponseEntity<Map<String, Object>> buildErrorResponse(HttpStatus status, String message, Map<String, String> validationErrors) {
		Map<String, Object> response = new HashMap<>();
		response.put("timestamp", LocalDateTime.now());
		response.put("status", status.value());
		response.put("message", message);
		
		if (validationErrors != null && !validationErrors.isEmpty()) {
			response.put("errors", validationErrors);
		}
		
		return ResponseEntity.status(status).body(response);
	}
}
