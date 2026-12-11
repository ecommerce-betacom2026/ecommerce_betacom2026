package com.ecommerce.dtos.input;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import java.math.BigDecimal;

import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Setter
@Getter
@ToString
public class OrderReq {

	@NotNull(groups = ValidationGroup.Update.class , message ="id not found")
	private Integer id;
	
	@NotNull(groups = ValidationGroup.Create.class , message ="user not found")
    private Integer userID;

	@NotNull(groups = {ValidationGroup.Create.class , ValidationGroup.Update.class} , message ="status null")
    private String status;

	@NotNull(groups = {ValidationGroup.Create.class , ValidationGroup.Update.class} , message ="address null")
    private String address;

	@NotNull(groups = {ValidationGroup.Create.class , ValidationGroup.Update.class} , message ="total null")
<<<<<<< HEAD
    private BigDecimal total;
=======
	private BigDecimal total;
	
	@NotNull(groups = ValidationGroup.Create.class , message ="createdAt time null")
    private LocalDateTime createdAt;

    
>>>>>>> branch 'devops' of git@github.com:ecommerce-betacom2026/ecommerce_betacom2026.git
}
