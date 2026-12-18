
package com.ordermanagement.controller;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.ordermanagement.DTO.OrderDTO;
import com.ordermanagement.entity.Order;
import com.ordermanagement.response.ApiResponse;
import com.ordermanagement.response.ErrorResponse;
import com.ordermanagement.service.OrderService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;

//@RestController
//@RequestMapping("/api/orders")

//Add a tag to OrderController
@RestController
@RequestMapping("/api/orders")
@Tag(name = "Order Management", description = "APIs for creating, retrieving, updating and deleting orders")
public class OrderController {

	private final OrderService orderService;

	public OrderController(OrderService orderService) {
		this.orderService = orderService;
	}

	// Get all orders using custom response.....

	// Adding Swagger documentation to Get end point
	@Operation(summary = "Get all orders", description = "Retrieves all orders from the database.")
	@ApiResponses(value = {
			@io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "200", description = "Orders fetched successfully") })

	@GetMapping
	public ResponseEntity<ApiResponse<List<OrderDTO>>> getAllOrders() {

		List<OrderDTO> orders = orderService.getAllOrders();

		ApiResponse<List<OrderDTO>> response = new ApiResponse<>("Orders fetched successfully", orders);

		return ResponseEntity.ok(response);
	}

	// Create new order Using custom response.....

	// Adding Swagger documentation to Post end point

	@Operation(summary = "Create a new order", description = "Creates a new customer order and saves it in the database.")
	@io.swagger.v3.oas.annotations.responses.ApiResponses({
			@io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "201", description = "Order created successfully"),
			@io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "400", description = "Invalid order details") })

	@PostMapping
	public ResponseEntity<ApiResponse<OrderDTO>> createOrder(@Valid @RequestBody OrderDTO order) {

		OrderDTO savedOrder = orderService.createOrder(order);

		ApiResponse<OrderDTO> response = new ApiResponse<>("Order created successfully", savedOrder);

		return new ResponseEntity<>(response, HttpStatus.CREATED);
	}

	// Update order using custom responses......

	// Adding Swagger documentation to Put end point
	@Operation(summary = "Update an existing order", description = "Updates order details using the order ID.")
	@ApiResponses(value = {
			@io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "200", description = "Order updated successfully"),
			@io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "400", description = "Invalid order details"),
			@io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "404", description = "Order not found") })

	@PutMapping("/{id}")
	public ResponseEntity<ApiResponse<OrderDTO>> updateOrder(@PathVariable Long id,
			@Valid @RequestBody OrderDTO order) {

		OrderDTO updatedOrder = orderService.updateOrder(id, order);
		ApiResponse<OrderDTO> response = new ApiResponse<>("Order updated successfully", updatedOrder);

		return ResponseEntity.ok(response);
	}

	// Delete order using custom responses.....

	// Adding Swagger documentation to Delete end point
	@Operation(summary = "Delete an order", description = "Deletes an existing order using its unique ID.")
	@ApiResponses(value = {
			@io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "200", description = "Order deleted successfully"),
			@io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "404", description = "Order not found") })

	@DeleteMapping("/{id}")
	public ResponseEntity<ApiResponse<String>> deleteOrder(@PathVariable Long id) {

		orderService.deleteOrder(id);

		ApiResponse<String> response = new ApiResponse<>("Order deleted successfully", null);

		return ResponseEntity.ok(response);
	}

	// Get order by ID using custom responses......

	// Adding Swagger documentation to Get Order by Id end point

	@Operation(summary = "Get order by ID", description = "Retrieves a specific order using its unique ID.")
	@ApiResponses(value = {
			@io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "200", description = "Order fetched successfully"),
			@io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "404", description = "Order not found", content = @io.swagger.v3.oas.annotations.media.Content(mediaType = "application/json", schema = @io.swagger.v3.oas.annotations.media.Schema(implementation = ErrorResponse.class))),
			@io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "500", description = "Unexpected internal server error", content = @io.swagger.v3.oas.annotations.media.Content(mediaType = "application/json", schema = @io.swagger.v3.oas.annotations.media.Schema(implementation = ErrorResponse.class))) })
	@GetMapping("/{id}")
	public ResponseEntity<ApiResponse<OrderDTO>> getOrderById(@PathVariable Long id) {

		OrderDTO order = orderService.getOrderById(id);

		ApiResponse<OrderDTO> response = new ApiResponse<>("Order fetched successfully", order);

		return ResponseEntity.ok(response);
	}

	// To get list of orders in page using Pagination

	// Swagger documentation for Pagination
	@Operation(summary = "Get orders with pagination", description = "Retrieves orders page by page using page number and page size.")
	@io.swagger.v3.oas.annotations.responses.ApiResponses({
			@io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "200", description = "Orders retrieved successfully"),
			@io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "400", description = "Invalid pagination parameters") })

	@GetMapping("/page")
	public Page<OrderDTO> getOrdersWithPagination(@RequestParam(defaultValue = "0") int page,
			@RequestParam(defaultValue = "5") int size, @RequestParam(defaultValue = "id") String sortBy) {

		return orderService.getAllOrders(page, size, sortBy);
	}

	// To sort orders using ascending order Using Sorting

	// Swagger documentation for Sorting API
	@Operation(summary = "Sort orders", description = "Retrieves orders sorted by the specified field.")
	@io.swagger.v3.oas.annotations.responses.ApiResponses({
			@io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "200", description = "Orders sorted successfully"),
			@io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "400", description = "Invalid sorting field") })

	@GetMapping("/sort")
	public List<Order> getSortedOrders(@RequestParam String field,
			@RequestParam(defaultValue = "asc") String direction) {

		return orderService.getSortedOrders(field, direction);
	}

	// Combined Pagination and Sorting

	// Swagger documentation for Sorting API
	@Operation(summary = "Get orders with pagination and sorting", description = "Retrieves orders page by page and sorts them using the selected field and direction.")
	@io.swagger.v3.oas.annotations.responses.ApiResponses({
			@io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "200", description = "Orders retrieved successfully"),
			@io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "400", description = "Invalid pagination or sorting parameters") })

	@GetMapping("/page-sort")
	public Page<OrderDTO> getOrdersWithPaginationAndSorting(

			@RequestParam(defaultValue = "0") int page,

			@RequestParam(defaultValue = "5") int size,

			@RequestParam(defaultValue = "id") String sortBy,

			@RequestParam(defaultValue = "asc") String direction) {

		return orderService.getOrdersWithPaginationAndSorting(page, size, sortBy, direction);
	}

//Add Search and Filter API end points

	// Search orders by customer name
	// Swagger documentation for CustomerName API
	@Operation(summary = "Search orders by customer name", description = "Retrieves all orders matching the given customer name.")
	@io.swagger.v3.oas.annotations.responses.ApiResponses({
			@io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "200", description = "Matching orders retrieved successfully"),
			@io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "400", description = "Invalid search parameter") })

	@GetMapping("/search/customer")
	public List<OrderDTO> searchByCustomerName(
			@RequestParam @Parameter(description = "Customer name to search for") String name) {

		return orderService.searchByCustomerName(name);
	}

	// Search orders by product name
	// Swagger documentation for CustomerName API
	@Operation(summary = "Search orders by product name", description = "Retrieves all orders matching the given product name.")
	@io.swagger.v3.oas.annotations.responses.ApiResponses({
			@io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "200", description = "Matching orders retrieved successfully"),
			@io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "400", description = "Invalid search parameter") })

	@GetMapping("/search/product")
	public List<OrderDTO> searchByProductName(
			@RequestParam @Parameter(description = "Product name to search for") String name) {

		return orderService.searchByProductName(name);
	}

	// Filter orders by status
	// Swagger documentation for CustomerName API
	@Operation(summary = "Filter orders by status", description = "Retrieves all orders matching the specified order status.")
	@io.swagger.v3.oas.annotations.responses.ApiResponses({
			@io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "200", description = "Orders filtered successfully"),
			@io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "400", description = "Invalid status parameter") })

	@GetMapping("/filter/status")
	public List<OrderDTO> filterByStatus(
			@RequestParam @Parameter(description = "Order status to filter by") String status) {

		return orderService.filterByStatus(status);
	}

	// Filter orders by price range
	// Swagger documentation for CustomerName API
	@Operation(summary = "Filter orders by price range", description = "Retrieves orders whose prices fall within the specified minimum and maximum price.")
	@io.swagger.v3.oas.annotations.responses.ApiResponses({
			@io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "200", description = "Orders filtered successfully"),
			@io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "400", description = "Invalid price range parameters") })

	@GetMapping("/filter/price")
	public List<OrderDTO> filterByPriceRange(
			@RequestParam @Parameter(description = "Minimum order price") double minPrice,

			@RequestParam @Parameter(description = "Maximum order price") double maxPrice) {

		return orderService.filterByPriceRange(minPrice, maxPrice);
	}

}
