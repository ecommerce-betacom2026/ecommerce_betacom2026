package com.ecommerce.repositories;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.ecommerce.models.Order;

public interface IOrderRepository extends JpaRepository<Order, Integer>{
	List<Order> findByUserId(Integer userID);
}
