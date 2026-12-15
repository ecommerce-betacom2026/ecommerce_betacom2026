package com.ecommerce.dtos.output;



import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@Builder
public class LoginDTO {
	
	private String tokenType;
	private String  accessToken;
}
