package com.ecommerce.mappers;

import java.util.List;

import com.ecommerce.dtos.output.OrderDTO;
import com.ecommerce.models.Order;


public class OrderMap {
	public static OrderDTO buildOrderDto(Order o) {
		return OrderDTO.builder()
				.id(o.getId())
				.address(o.getAddress())
				.orderItems(OrderItemMap.buildOrderItemDto(o.getOrderItems()))
				.status(o.getStatus().toString())
				.total(o.getTotal())
				.build();
	}
	
	public static List<OrderDTO> buildOrderDto(List<Order> o){
		return o.stream()
				.map(pr -> buildOrderDto(pr))
				.toList();
	}
}
