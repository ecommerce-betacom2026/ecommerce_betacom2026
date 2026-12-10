package com.ecommerce.dtos.input;

import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@ToString
public class PaymentReq {

	@NotNull(groups = {ValidationGroup.Update.class , ValidationGroup.Create.class} , message = "payment-no-id" )
	private Integer id;
	
	@NotNull(groups = {ValidationGroup.Create.class , ValidationGroup.Update.class} , message = "order-no-id" )	
    private Integer orderId;
	
	@NotNull(groups = ValidationGroup.Create.class , message = "payment-no-status" )	
	private String status;
	
    private Integer amount;

	
	
}
