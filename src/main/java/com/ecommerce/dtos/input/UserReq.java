package com.ecommerce.dtos.input;

import java.time.LocalDate;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@NoArgsConstructor
@ToString
public class UserReq {
	
	@NotNull(groups = ValidationGroup.Update.class , message ="user non trovato")
	private Integer id;
		
	@NotNull(groups = {ValidationGroup.Create.class , ValidationGroup.Update.class} , message ="username non valido")
	private String userName;
	
	@NotNull(groups = {ValidationGroup.Create.class , ValidationGroup.Update.class} , message ="password non valida")
	private String password;
	
	@Email (groups = {ValidationGroup.Create.class , ValidationGroup.Update.class} , message = "email non valida")
	private String email;
	
	@NotNull(groups = {ValidationGroup.Create.class , ValidationGroup.Update.class} , message ="data non valida")
	private LocalDate birthDate;
		
}
