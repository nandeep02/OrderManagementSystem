
package com.ordermanagement.response;

import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "Standard API error response")
public class ErrorResponse {

	@Schema(description = "Error message", example = "Order not found with ID: 999")
	private String message;

	@Schema(description = "Error details returned by the API", nullable = true)
	private Object data;

	public ErrorResponse() {
	}

	public ErrorResponse(String message, Object data) {
		this.message = message;
		this.data = data;
	}

	public String getMessage() {
		return message;
	}

	public Object getData() {
		return data;
	}
}
