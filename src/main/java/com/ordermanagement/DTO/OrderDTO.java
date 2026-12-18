package com.ordermanagement.DTO;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.Positive;
import io.swagger.v3.oas.annotations.media.Schema;

public class OrderDTO {
	// Swagger documentation for Add Schema annotations to fields
	@Schema(description = "Unique order ID")
	private long id;

	public long getId() {
		return id;
	}

	public void setId(long id) {
		this.id = id;
	}

	@Schema(description = "Name of the customer")
	@NotBlank(message = "Customer name is required")
	private String customerName;

	@Schema(description = "Name of the ordered product")
	@NotBlank(message = "Product name is required")
	private String productName;

	@Schema(description = "Number of products ordered")
	@Min(value = 1, message = "Quantity must be at least 1")
	private int quantity;

	@Schema(description = "Price of the order")
	@Positive(message = "Price must be greater than 0")
	private double price;

	@Schema(description = "Current order status")
	private String status;

	public OrderDTO() {

	}

	public String getCustomerName() {
		return customerName;
	}

	public void setCustomerName(String customerName) {
		this.customerName = customerName;
	}

	public String getProductName() {
		return productName;
	}

	public void setProductName(String productName) {
		this.productName = productName;
	}

	public int getQuantity() {
		return quantity;
	}

	public void setQuantity(int quantity) {
		this.quantity = quantity;
	}

	public double getPrice() {
		return price;
	}

	public void setPrice(double price) {
		this.price = price;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}
}