package com.ecommerce.services.interfaces;

import java.util.List;

import com.ecommerce.dtos.input.CategoryReq;
import com.ecommerce.dtos.output.CategoryDTO;

public interface ICategoryServices {

	CategoryDTO create (CategoryReq req) throws Exception;
	CategoryDTO update (CategoryReq req) throws Exception;
	void delete (Integer id) throws Exception;
	CategoryDTO findById (Integer id) throws Exception;
	List<CategoryDTO> findAll() throws Exception;
	
}
