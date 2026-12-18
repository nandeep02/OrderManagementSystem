package com.ordermanagement.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.ordermanagement.entity.Order;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;

public interface OrderRepository extends JpaRepository<Order, Long> {

	// implementing Search and Filter API in your existing Order Management System

	// Search by customer name
	List<Order> findByCustomerNameContainingIgnoreCase(String customerName);

	// Search by product name
	List<Order> findByProductNameContainingIgnoreCase(String productName);

	// Filter by status
	List<Order> findByStatusIgnoreCase(String status);

	// Filter by price range
	List<Order> findByPriceBetween(double minPrice, double maxPrice);

	// repository method to find orders by user
	List<Order> findByUserId(Long userId);

	//// repository method to findById orderId and OwnerId user
	Optional<Order> findByIdAndUserId(Long id, Long userId);

	// repository method
	List<Order> findByUserIdAndCustomerNameContainingIgnoreCase(Long userId, String customerName);

	// repository method
	List<Order> findByUserIdAndProductNameContainingIgnoreCase(Long userId, String productName);

	// repository method
	List<Order> findByUserIdAndStatusIgnoreCase(Long userId, String status);

	// repository method
	List<Order> findByUserIdAndPriceBetween(Long userId, double minPrice, double maxPrice);

	// repository method
	Page<Order> findByUserId(Long userId, Pageable pageable);
	
	// repository method
	List<Order> findByUserId(Long userId, Sort sort);
}
