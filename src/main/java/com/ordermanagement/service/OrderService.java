package com.ordermanagement.service;

import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import com.ordermanagement.DTO.OrderDTO;
import com.ordermanagement.entity.Order;
import com.ordermanagement.entity.User;
import com.ordermanagement.exception.ResourceNotFoundException;
import com.ordermanagement.repository.OrderRepository;
import com.ordermanagement.repository.UserRepository;

@Service
public class OrderService {

	// Adding Logger to OrderService
	private static final Logger logger = LoggerFactory.getLogger(OrderService.class);

	private final OrderRepository orderRepository;
	private final UserRepository userRepository;

	public OrderService(OrderRepository orderRepository, UserRepository userRepository) {
		this.orderRepository = orderRepository;
		this.userRepository = userRepository;
	}

	// Get all orders based on logged-in user's role

	public List<OrderDTO> getAllOrders() {

		Authentication authentication = SecurityContextHolder.getContext().getAuthentication();

		String email = authentication.getName();

		User user = userRepository.findByEmail(email).orElseThrow(() -> new RuntimeException("User not found"));

		List<Order> orders;

		// ADMIN can view all orders
		if (authentication.getAuthorities().stream()
				.anyMatch(authority -> authority.getAuthority().equals("ROLE_ADMIN"))) {

			orders = orderRepository.findAll();

		} else {

			// USER can view only their own orders
			orders = orderRepository.findByUserId(user.getId());
		}

		return orders.stream().map(this::convertToDTO).toList();
	}

	// Create new order
	public OrderDTO createOrder(OrderDTO dto) {

		logger.info("Creating a new order for customer: {}", dto.getCustomerName());

		// Get logged-in user's email
		Authentication authentication = SecurityContextHolder.getContext().getAuthentication();

		String email = authentication.getName();

		// Find user from database
		User user = userRepository.findByEmail(email).orElseThrow(() -> new RuntimeException("User not found"));

		// Convert DTO into Entity
		Order order = convertToEntity(dto);

		// Assign order ownership
		order.setUser(user);

		// Save order
		Order savedOrder = orderRepository.save(order);

		logger.info("Order created successfully with ID: {}", savedOrder.getId());

		return convertToDTO(savedOrder);
	}

	// Update Order logging and update logic while adding ownership verification.
	public OrderDTO updateOrder(Long id, OrderDTO newOrder) {

		logger.info("Updating order with ID: {}", id);

		Authentication authentication = SecurityContextHolder.getContext().getAuthentication();

		String email = authentication.getName();

		User user = userRepository.findByEmail(email).orElseThrow(() -> new RuntimeException("User not found"));

		Order oldOrder;

		// ADMIN can update any order
		if (authentication.getAuthorities().stream()
				.anyMatch(authority -> authority.getAuthority().equals("ROLE_ADMIN"))) {

			oldOrder = orderRepository.findById(id)
					.orElseThrow(() -> new ResourceNotFoundException("Order not found with ID: " + id));

		} else {

			// USER can update only their own order
			oldOrder = orderRepository.findByIdAndUserId(id, user.getId())
					.orElseThrow(() -> new ResourceNotFoundException("Order not found with ID: " + id));
		}

		oldOrder.setCustomerName(newOrder.getCustomerName());
		oldOrder.setProductName(newOrder.getProductName());
		oldOrder.setQuantity(newOrder.getQuantity());
		oldOrder.setPrice(newOrder.getPrice());
		oldOrder.setStatus(newOrder.getStatus());

		Order updatedOrder = orderRepository.save(oldOrder);

		logger.info("Order updated successfully with ID: {}", id);

		return convertToDTO(updatedOrder);
	}

	// Delete order logging and delete logic while adding ownership verification
	public String deleteOrder(Long id) {

		logger.info("Deleting order with ID: {}", id);

		Authentication authentication = SecurityContextHolder.getContext().getAuthentication();

		String email = authentication.getName();

		User user = userRepository.findByEmail(email).orElseThrow(() -> new RuntimeException("User not found"));

		Order order;

		// ADMIN can delete any order
		if (authentication.getAuthorities().stream()
				.anyMatch(authority -> authority.getAuthority().equals("ROLE_ADMIN"))) {

			order = orderRepository.findById(id)
					.orElseThrow(() -> new ResourceNotFoundException("Order not found with ID: " + id));

		} else {

			// USER can delete only their own order
			order = orderRepository.findByIdAndUserId(id, user.getId())
					.orElseThrow(() -> new ResourceNotFoundException("Order not found with ID: " + id));
		}

		// Delete the order
		orderRepository.delete(order);

		logger.info("Order deleted successfully with ID: {}", id);

		return "Order deleted successfully";
	}

	// Get order by ID based on logged-in user's role
	public OrderDTO getOrderById(Long id) {

		Authentication authentication = SecurityContextHolder.getContext().getAuthentication();

		String email = authentication.getName();

		User user = userRepository.findByEmail(email).orElseThrow(() -> new RuntimeException("User not found"));

		Order order;

		// ADMIN can access any order
		if (authentication.getAuthorities().stream()
				.anyMatch(authority -> authority.getAuthority().equals("ROLE_ADMIN"))) {

			order = orderRepository.findById(id)
					.orElseThrow(() -> new ResourceNotFoundException("Order not found with ID: " + id));

		} else {

			// USER can access only their own order
			order = orderRepository.findByIdAndUserId(id, user.getId())
					.orElseThrow(() -> new ResourceNotFoundException("Order not found with ID: " + id));
		}

		return convertToDTO(order);
	}

	private OrderDTO convertToDTO(Order order) {

		OrderDTO dto = new OrderDTO();

		dto.setId(order.getId());
		dto.setCustomerName(order.getCustomerName());
		dto.setProductName(order.getProductName());
		dto.setQuantity(order.getQuantity());
		dto.setPrice(order.getPrice());
		dto.setStatus(order.getStatus());

		return dto;
	}

	private Order convertToEntity(OrderDTO dto) {

		Order order = new Order();

		order.setCustomerName(dto.getCustomerName());
		order.setProductName(dto.getProductName());
		order.setQuantity(dto.getQuantity());
		order.setPrice(dto.getPrice());
		order.setStatus(dto.getStatus());

		return order;
	}

	// Pagination based on logged-in user's role
	public Page<OrderDTO> getAllOrders(int page, int size, String sortBy) {

		Pageable pageable = PageRequest.of(page, size, Sort.by(sortBy).ascending());

		Authentication authentication = SecurityContextHolder.getContext().getAuthentication();

		String email = authentication.getName();

		User user = userRepository.findByEmail(email).orElseThrow(() -> new RuntimeException("User not found"));

		Page<Order> orders;

		// ADMIN can view all orders
		if (authentication.getAuthorities().stream()
				.anyMatch(authority -> authority.getAuthority().equals("ROLE_ADMIN"))) {

			orders = orderRepository.findAll(pageable);

		} else {

			// USER can view only their own orders
			orders = orderRepository.findByUserId(user.getId(), pageable);
		}

		return orders.map(this::convertToDTO);
	}


	// Sorting orders based on fields and logged-in user's role
	public List<Order> getSortedOrders(String field, String direction) {

		Sort sort;

		if (direction.equalsIgnoreCase("desc")) {
			sort = Sort.by(field).descending();
		} else {
			sort = Sort.by(field).ascending();
		}

		Authentication authentication = SecurityContextHolder.getContext().getAuthentication();

		String email = authentication.getName();

		User user = userRepository.findByEmail(email).orElseThrow(() -> new RuntimeException("User not found"));

		// ADMIN can view all sorted orders
		if (authentication.getAuthorities().stream()
				.anyMatch(authority -> authority.getAuthority().equals("ROLE_ADMIN"))) {

			return orderRepository.findAll(sort);

		} else {

			// USER can view only their own sorted orders
			return orderRepository.findByUserId(user.getId(), sort);
		}
	}

	// Combined pagination and sorting
	public Page<OrderDTO> getOrdersWithPaginationAndSorting(int page, int size, String sortBy, String direction) {

		Sort sort;

		if (direction.equalsIgnoreCase("desc")) {
			sort = Sort.by(sortBy).descending();
		} else {
			sort = Sort.by(sortBy).ascending();
		}

		Pageable pageable = PageRequest.of(page, size, sort);

		Authentication authentication = SecurityContextHolder.getContext().getAuthentication();

		String email = authentication.getName();

		User user = userRepository.findByEmail(email).orElseThrow(() -> new RuntimeException("User not found"));

		Page<Order> orders;

		// ADMIN can view all orders
		if (authentication.getAuthorities().stream()
				.anyMatch(authority -> authority.getAuthority().equals("ROLE_ADMIN"))) {

			orders = orderRepository.findAll(pageable);

		} else {

			// USER can view only their own orders
			orders = orderRepository.findByUserId(user.getId(), pageable);
		}

		return orders.map(this::convertToDTO);
	}

	// Add Search and Filter methods
	// Search orders by customer name
	public List<OrderDTO> searchByCustomerName(String customerName) {

		Authentication authentication = SecurityContextHolder.getContext().getAuthentication();

		String email = authentication.getName();

		User user = userRepository.findByEmail(email).orElseThrow(() -> new RuntimeException("User not found"));

		List<Order> orders;

		// ADMIN can search all orders
		if (authentication.getAuthorities().stream()
				.anyMatch(authority -> authority.getAuthority().equals("ROLE_ADMIN"))) {

			orders = orderRepository.findByCustomerNameContainingIgnoreCase(customerName);

		} else {

			// USER can search only their own orders
			orders = orderRepository.findByUserIdAndCustomerNameContainingIgnoreCase(user.getId(), customerName);
		}

		return orders.stream().map(this::convertToDTO).toList();
	}

	// Search orders by product name
	public List<OrderDTO> searchByProductName(String productName) {

		Authentication authentication = SecurityContextHolder.getContext().getAuthentication();

		String email = authentication.getName();

		User user = userRepository.findByEmail(email).orElseThrow(() -> new RuntimeException("User not found"));

		List<Order> orders;

		// ADMIN can search all orders
		if (authentication.getAuthorities().stream()
				.anyMatch(authority -> authority.getAuthority().equals("ROLE_ADMIN"))) {

			orders = orderRepository.findByProductNameContainingIgnoreCase(productName);

		} else {

			// USER can search only their own orders
			orders = orderRepository.findByUserIdAndProductNameContainingIgnoreCase(user.getId(), productName);
		}

		return orders.stream().map(this::convertToDTO).toList();
	}

	// Filter orders by status
	public List<OrderDTO> filterByStatus(String status) {

		Authentication authentication = SecurityContextHolder.getContext().getAuthentication();

		String email = authentication.getName();

		User user = userRepository.findByEmail(email).orElseThrow(() -> new RuntimeException("User not found"));

		List<Order> orders;

		// ADMIN can filter all orders
		if (authentication.getAuthorities().stream()
				.anyMatch(authority -> authority.getAuthority().equals("ROLE_ADMIN"))) {

			orders = orderRepository.findByStatusIgnoreCase(status);

		} else {

			// USER can filter only their own orders
			orders = orderRepository.findByUserIdAndStatusIgnoreCase(user.getId(), status);
		}

		return orders.stream().map(this::convertToDTO).toList();
	}

	// Filter orders by price range

	public List<OrderDTO> filterByPriceRange(double minPrice, double maxPrice) {

		Authentication authentication = SecurityContextHolder.getContext().getAuthentication();

		String email = authentication.getName();

		User user = userRepository.findByEmail(email).orElseThrow(() -> new RuntimeException("User not found"));

		List<Order> orders;

		// ADMIN can filter all orders
		if (authentication.getAuthorities().stream()
				.anyMatch(authority -> authority.getAuthority().equals("ROLE_ADMIN"))) {

			orders = orderRepository.findByPriceBetween(minPrice, maxPrice);

		} else {

			// USER can filter only their own orders
			orders = orderRepository.findByUserIdAndPriceBetween(user.getId(), minPrice, maxPrice);
		}

		return orders.stream().map(this::convertToDTO).toList();
	}

}
