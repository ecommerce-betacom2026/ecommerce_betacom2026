package com.ecommerce.dtos.output;

import java.time.LocalDate;

import com.ecommerce.enums.Roles;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@NoArgsConstructor
@Builder
@AllArgsConstructor
@ToString
public class ProductDTO {
	
	private Integer id;

    private String name;

    private String description;

    private Integer price;

    private Integer productStock;

    private Integer categoryId;

    private String categoryName;
}
