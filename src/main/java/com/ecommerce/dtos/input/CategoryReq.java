package com.ecommerce.dtos.input;

import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Setter
@Getter
@ToString
public class CategoryReq {

	@NotNull(groups = ValidationGroup.Update.class , message = "categoria-no-id" )
	private Integer id;
	
	@NotNull(groups = {ValidationGroup.Create.class , ValidationGroup.Update.class} , message = "manca-nome" )	
	private String nome;
}
