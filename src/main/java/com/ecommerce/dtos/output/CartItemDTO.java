package com.ecommerce.dtos.output;

import java.math.BigDecimal;

import com.ecommerce.models.Cart;
import com.ecommerce.models.Product;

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
public class CartItemDTO {
	
    private Integer id;
    private Integer quantity;
    private ProductDTO product;
    private BigDecimal subtotal;
    //rimosso id
    
}
