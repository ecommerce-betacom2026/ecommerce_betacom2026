package com.ecommerce.mappers;

import java.util.List;

import com.ecommerce.dtos.output.UserDTO;
import com.ecommerce.models.User;

public class UserMap {

	public static UserDTO buildUserDto(User u) {
		return UserDTO.builder()
				.id(u.getId())
				.role(u.getRole())
				.userName(u.getUserName())
				.email(u.getEmail())
				.birthDate(u.getBirthDate())
				.build();
	}
	
	public static List<UserDTO> buildUserDto(List<User> u){
		return u.stream()
				.map(us -> buildUserDto(us))
				.toList();
	}
	
}
