package com.ecommerce.dtos.input;


import com.ecommerce.models.Cart;
import com.ecommerce.models.Product;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;

public class CartItemReq {
	@NotNull(groups = ValidationGroup.Update.class , message = "Id non presente" )
	private Integer id;
	@NotNull(groups = ValidationGroup.Create.class , message = "Quantità nulla" )
	@PositiveOrZero (groups = {ValidationGroup.Create.class, ValidationGroup.Update.class} ,message = "Quantità invalida")
    private Integer quantity;
	@NotNull (groups = {ValidationGroup.Create.class, ValidationGroup.Update.class} ,message = "Carrello nullo")
    private Integer cartID;
	@NotNull (groups = {ValidationGroup.Create.class, ValidationGroup.Update.class} ,message = "Prodotto nullo")
    private Integer productID;

}
