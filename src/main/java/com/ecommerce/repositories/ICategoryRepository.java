package com.ecommerce.repositories;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.ecommerce.models.Category;

public interface ICategoryRepository extends JpaRepository<Category, Integer>{

	List<Category> findByActiveTrue();

}
