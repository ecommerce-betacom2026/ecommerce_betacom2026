package com.ecommerce.models;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import com.ecommerce.enums.Roles;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
@Table(name = "users")
public class User {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer id;
	
	@Column(nullable = false)
	private Boolean active = true;
	
	@Column(nullable = false, unique = true, length = 100, name = "username")
	private String userName;
	
	@Column(nullable = false, length = 60, name = "password")
	private String password;
	
	@Column(nullable = false, name = "email", length = 100)
	private String email;
	
	@Enumerated(EnumType.STRING)
	private Roles role = Roles.USER;
	
	@Column(name = "birth_date", nullable = false)
	private LocalDate birthDate;
	
	@OneToMany(mappedBy = "user")
	private List<Order> orders = new ArrayList<>();
	
	@OneToMany(mappedBy = "user")
	private List<Rating> ratings = new ArrayList<>();
	
	@OneToOne(mappedBy = "user", cascade = CascadeType.ALL)
	private Cart cart;
	
	
	

}
