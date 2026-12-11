package com.ecommerce.services.interfaces;

import java.util.List;

import com.ecommerce.dtos.input.RatingReq;
import com.ecommerce.dtos.output.RatingDTO;

public interface IRatingServices {
	
	RatingDTO create (RatingReq req) throws Exception;
	RatingDTO update (RatingReq req) throws Exception;
	void delete (Integer id) throws Exception;
	List<RatingDTO> findByProduct (Integer productID) throws Exception;
}
