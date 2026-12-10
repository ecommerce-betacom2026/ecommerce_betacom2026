package com.ecommerce.dtos.output;

import java.util.ArrayList;
import java.util.List;

import com.ecommerce.models.Product;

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
public class CategoryDTO {

	private Integer id;
	private String nome;
	List<ProductDTO> products = new ArrayList<>();

}
