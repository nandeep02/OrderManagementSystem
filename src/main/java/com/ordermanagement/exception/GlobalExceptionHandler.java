package com.ordermanagement.exception;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import com.ordermanagement.response.ApiResponse;

@RestControllerAdvice
public class GlobalExceptionHandler {

	// Adding Logger to OrderService
	private static final Logger logger = LoggerFactory.getLogger(GlobalExceptionHandler.class);

	// custom exception response
	// Adding Swagger documentation for these error response

	@io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "404", description = "Order not found")
	@ExceptionHandler(ResourceNotFoundException.class)
	public ResponseEntity<ApiResponse<String>> handleResourceNotFound(ResourceNotFoundException ex) {
		// add the logging statement.
		logger.warn("Resource not found: {}", ex.getMessage());
		ApiResponse<String> response = new ApiResponse<>(ex.getMessage(), null);

		return new ResponseEntity<>(response, HttpStatus.NOT_FOUND);
	}

	// Custom Validation Exception Response
	// Adding Swagger documentation for these error response

	@io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "400", description = "Validation failed. Check the request fields.")
	@ExceptionHandler(MethodArgumentNotValidException.class)
	public ResponseEntity<ApiResponse<List<String>>> handleValidationException(MethodArgumentNotValidException ex) {
		// add the logging statement.
		logger.warn("Validation failed: {}", ex.getMessage());
		List<String> errors = ex.getBindingResult().getFieldErrors().stream()
				.map(error -> error.getField() + ": " + error.getDefaultMessage()).toList();

		ApiResponse<List<String>> response = new ApiResponse<>("Validation failed", errors);

		return new ResponseEntity<>(response, HttpStatus.BAD_REQUEST);
	}

	// Handle Global Exceptions (500 Internal Server Error)
	// Adding Swagger documentation for these error response

	@io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "500", description = "Unexpected internal server error")
	@ExceptionHandler(Exception.class)
	public ResponseEntity<ApiResponse<String>> handleGlobalException(Exception ex) {
		// add the logging statement.
		logger.error("Unexpected application error", ex);
		ApiResponse<String> response = new ApiResponse<>("Something went wrong. Please try again later.", null);

		return new ResponseEntity<>(response, HttpStatus.INTERNAL_SERVER_ERROR);
	}
}
