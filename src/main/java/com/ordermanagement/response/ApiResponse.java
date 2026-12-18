package com.ordermanagement.response;

import io.swagger.v3.oas.annotations.media.Schema;

public class ApiResponse<T> {
//T means the response can contain different types of data, such as an OrderDTO or a list of orders.
//message contains the success or error message.
//data contains the actual response information.
	private String message;
	private T data;

	public ApiResponse(String message, T data) {
		this.message = message;
		this.data = data;
	}

	//Adding Swagger documentation schema descriptions to your ApiResponse
	@Schema(description = "Message describing the API operation result", example = "Order created successfully")
	public String getMessage() {
		return message;
	}

	//Adding Swagger documentation schema descriptions to your ApiResponse
	@Schema(description = "Actual response data returned by the API")
	public T getData() {
		return data;
	}
}
