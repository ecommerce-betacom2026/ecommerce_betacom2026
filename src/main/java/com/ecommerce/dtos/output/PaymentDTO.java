package com.ecommerce.dtos.output;

import java.math.BigDecimal;

import com.ecommerce.models.Order;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class PaymentDTO {
	
	private Integer id;
    private Order order;
    private String status;
    private BigDecimal amount;

}
