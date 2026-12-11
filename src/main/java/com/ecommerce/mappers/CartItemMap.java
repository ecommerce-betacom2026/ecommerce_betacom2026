package com.ecommerce.mappers;

import java.math.BigDecimal;
import java.util.List;

import com.ecommerce.dtos.input.CartItemReq;
import com.ecommerce.dtos.output.CartItemDTO;
import com.ecommerce.dtos.output.OrderItemDTO;
import com.ecommerce.models.CartItem;
import com.ecommerce.models.OrderItem;

public class CartItemMap {
	public static CartItemDTO buildCartItemDto(CartItem item) {
        return CartItemDTO.builder()
                .id(item.getId())
                .quantity(item.getQuantity())
                .product(ProductMap.buildProductDto(item.getProduct()))
                .subtotal(
                		item.getProduct().getPrice().multiply(
                				BigDecimal.valueOf(item.getQuantity()))
        		)
                .build();
    }
	
	public static List<CartItemDTO> buildCartItemDto(List<CartItem> items) {
		return items.stream()
			.map(i -> buildCartItemDto(i))
			.toList();
	}
}
