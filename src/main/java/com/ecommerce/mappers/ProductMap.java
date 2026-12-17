package com.ecommerce.mappers;

import java.util.List;

import com.ecommerce.dtos.output.ProductDTO;
import com.ecommerce.models.Product;

public class ProductMap {
	public static ProductDTO buildProductDto(Product p) {
		return ProductDTO.builder()
				.id(p.getId())
				.name(p.getName())
				.description(p.getDescription())
				.price(p.getPrice())
				.categoryName(p.getCategory().getName())
				.productStock(p.getProductStock())
				.categoryId(p.getCategory().getId())
				.image(p.getImage())
				.build();
	}
	
	public static List<ProductDTO> buildProductDto(List<Product> p){
		return p.stream()
				.map(pr -> buildProductDto(pr))
				.toList();
	}
}
