package com.deloitte.issue.exception;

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

	// Handle invalid JSON input (including invalid enum values)
	@ExceptionHandler(HttpMessageNotReadableException.class)
	public ResponseEntity<Map<String, Object>> handleInvalidInput(HttpMessageNotReadableException ex) {
		String message = ex.getMessage();
		
		// Extract cleaner message for enum errors
		if (message != null && message.contains("not one of the values accepted for Enum")) {
			message = "Invalid value provided. Please check enum fields (priority, status, type)";
		} else {
			message = "Invalid input format. Please check your request data";
		}
		
		return buildErrorResponse(HttpStatus.BAD_REQUEST, message, null);
	}

	// Handle IssueNotFoundException
	@ExceptionHandler(IssueNotFoundException.class)
	public ResponseEntity<Map<String, Object>> handleIssueNotFound(IssueNotFoundException ex) {
		return buildErrorResponse(HttpStatus.NOT_FOUND, ex.getMessage(), null);
	}

	// Handle IllegalArgumentException (from service layer null checks)
	@ExceptionHandler(IllegalArgumentException.class)
	public ResponseEntity<Map<String, Object>> handleIllegalArgument(IllegalArgumentException ex) {
		return buildErrorResponse(HttpStatus.BAD_REQUEST, ex.getMessage(), null);
	}

	// Handle constraint violations on path variables
	@ExceptionHandler(jakarta.validation.ConstraintViolationException.class)
	public ResponseEntity<Map<String, Object>> handleConstraintViolation(jakarta.validation.ConstraintViolationException ex) {
		Map<String, String> errors = new HashMap<>();
		
		ex.getConstraintViolations().forEach(violation -> {
			String propertyPath = violation.getPropertyPath().toString();
			String message = violation.getMessage();
			errors.put(propertyPath, message);
		});
		
		return buildErrorResponse(HttpStatus.BAD_REQUEST, "Validation Failed", errors);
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
