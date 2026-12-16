package com.ecommerce.repositories;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.ecommerce.models.User;

public interface IUserRepository extends JpaRepository<User, Integer> {
	Boolean existsByUserName(String userName);
	
	Boolean existsByEmail(String email);
	
	List<User> findByActiveTrue();
	
	List<User> findByActiveFalse();
	
	Optional<User> findByUserName(String username);
}
