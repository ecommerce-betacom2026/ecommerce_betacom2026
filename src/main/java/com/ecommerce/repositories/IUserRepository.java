package com.ecommerce.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.ecommerce.models.User;

public interface IUserRepository extends JpaRepository<User, Integer> {
	boolean existsByUserName(String userName);
	
	boolean existsByEmail(String email);
}
