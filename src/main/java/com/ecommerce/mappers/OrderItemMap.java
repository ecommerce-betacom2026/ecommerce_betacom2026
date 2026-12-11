package com.ecommerce.mappers;

import java.math.BigDecimal;
import java.util.List;

import com.ecommerce.dtos.output.OrderItemDTO;
import com.ecommerce.models.OrderItem;

public class OrderItemMap {
	public static OrderItemDTO buildOrderItemDto(OrderItem item) {

        return OrderItemDTO.builder()
                .id(item.getId())
                .quantity(item.getQuantity())
                .unitPrice(item.getUnitPrice())
                .subtotal(item.getUnitPrice().multiply(
                        BigDecimal.valueOf(item.getQuantity())
                ))
                .build();
    }
	
	public static List<OrderItemDTO> buildOrderItemDto(List<OrderItem> items) {
		return items.stream()
			.map(i -> buildOrderItemDto(i))
			.toList();
	}
}
