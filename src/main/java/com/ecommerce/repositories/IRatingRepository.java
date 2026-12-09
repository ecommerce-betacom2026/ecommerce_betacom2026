package com.ecommerce.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.ecommerce.models.Rating;

public interface IRatingRepository extends JpaRepository<Rating, Integer>{

}
