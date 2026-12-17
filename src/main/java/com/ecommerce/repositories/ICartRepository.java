package com.ecommerce.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.ecommerce.dtos.output.CartDTO;
import com.ecommerce.models.Cart;

public interface ICartRepository extends JpaRepository<Cart, Integer>{
	Boolean existsByUserId(Integer userID);
	CartDTO findByUserId(Integer userID);

}
