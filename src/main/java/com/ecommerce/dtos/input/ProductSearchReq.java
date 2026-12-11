package com.ecommerce.dtos.input;

import java.math.BigDecimal;

import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Setter
@Getter
@ToString
public class ProductSearchReq {

	private String name;
	private String description;
	private Integer categoryID;
	private BigDecimal price;
	private Boolean inStock;
}
