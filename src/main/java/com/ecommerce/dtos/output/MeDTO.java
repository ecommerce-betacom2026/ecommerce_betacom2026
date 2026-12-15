package com.ecommerce.dtos.output;



import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Builder
public class MeDTO {

	private Integer id;
	private String userName;
	private String role;
	private Integer itemsCount;
}
