package com.ecommerce.repositories;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.ecommerce.models.Order;
import com.ecommerce.models.Rating;

public interface IRatingRepository extends JpaRepository<Rating, Integer>{
	List<Rating> findByProductId(Integer productId);
}
