package com.ecommerce.dtos.output;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@ToString
public class OrderDTO {

	private Integer id;
    private String status;
    private String address;
    private LocalDateTime createdAt;
    private List<OrderItemDTO> orderItems;
    private BigDecimal total;
}
