package com.ecommerce.dtos.output;

import java.math.BigDecimal;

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
public class ProductDTO {
	
	private Integer id;
    private String name;
    private String description;
    private BigDecimal price;
    private Integer productStock;
    private Integer categoryId;
    private String categoryName;
    private String image;
}
