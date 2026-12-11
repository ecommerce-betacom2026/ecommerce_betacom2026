package com.ecommerce.mappers;

import java.math.BigDecimal;

import com.ecommerce.dtos.output.CartDTO;
import com.ecommerce.models.Cart;

public class CartMap {
	public static CartDTO buildCartDto(Cart c) {
		return CartDTO.builder()
				.id(c.getId())
				.cartItems(CartItemMap.buildCartItemDto(c.getCartItems()))
				.total(
						c.getCartItems().stream()
							.map(item -> item.getProduct().getPrice()
									.multiply(BigDecimal.valueOf(item.getQuantity())))
								.reduce(BigDecimal.ZERO, BigDecimal::add)) //A è il totale accumulato fino a quel momento, B è il nuovo subtotale da aggiungere
				.build();
	}
}
