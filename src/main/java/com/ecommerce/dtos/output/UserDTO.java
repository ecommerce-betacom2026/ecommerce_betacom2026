package com.ecommerce.dtos.output;

import java.time.LocalDate;

import com.ecommerce.enums.Roles;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@NoArgsConstructor
@Builder
@AllArgsConstructor
@ToString
public class UserDTO {
	
	private Integer id;
	
	private String userName;
	
	private String email;
	
	private Roles role;
	
	private LocalDate birthDate;
}
