package com.ecommerce.services.interfaces;

import java.math.BigDecimal;
import java.util.List;

import com.ecommerce.dtos.input.ProductReq;
import com.ecommerce.dtos.output.ProductDTO;

public interface IProductServices {
	
	ProductDTO create (ProductReq req) throws Exception; 
	ProductDTO update (ProductReq req) throws Exception; 
	void delete (Integer id) throws Exception;
	List<ProductDTO> search(String name, String description, Integer categoryID, BigDecimal price, Boolean inStock) throws Exception;
	ProductDTO findById (Integer id) throws Exception;
	//ProductDTO findByCategory (Integer categoryID) throws Exception;
	//List<ProductDTO> findInStock (Boolean inStock) throws Exception; //tutti i prodotti con Stock > 0;
 
}
