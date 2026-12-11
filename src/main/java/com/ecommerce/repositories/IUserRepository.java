package com.ecommerce.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.ecommerce.models.User;

public interface IUserRepository extends JpaRepository<User, Integer> {
	Boolean existsByUserName(String userName);
	
	Boolean existsByEmail(String email);
}
