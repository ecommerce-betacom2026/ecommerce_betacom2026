package com.ecommerce.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.ecommerce.models.OrderItem;

public interface IOrderItemRepository extends JpaRepository<OrderItem, Integer>{

}
