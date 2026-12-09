package com.ecommerce.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.ecommerce.models.Order;

public interface IOrderRepository extends JpaRepository<Order, Integer>{

}
