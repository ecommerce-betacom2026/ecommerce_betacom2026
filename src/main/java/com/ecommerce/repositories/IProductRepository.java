package com.ecommerce.repositories;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

import com.ecommerce.dtos.output.ProductDTO;
import com.ecommerce.models.Product;

public interface IProductRepository extends JpaRepository<Product, Integer>,
											JpaSpecificationExecutor<Product>{

	List<ProductDTO> findInStock ();
	
	List<Product> findByActiveTrue();
	
	
}
