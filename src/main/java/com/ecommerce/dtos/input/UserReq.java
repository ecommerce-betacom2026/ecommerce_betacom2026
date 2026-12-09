package com.ecommerce.dtos.input;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import com.ecommerce.enums.Roles;
import com.ecommerce.models.Cart;
import com.ecommerce.models.Order;
import com.ecommerce.models.Rating;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OneToOne;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@NoArgsConstructor
@ToString
public class UserReq {
		
		private String userName;
		
		private String password;
		
		private String email;
		
		private LocalDate birthDate;
		
}
