package com.ecommerce.services.interfaces;

import java.util.List;

import com.ecommerce.dtos.input.RatingReq;
import com.ecommerce.dtos.output.RatingDTO;

public interface IRatingServices {
	
	RatingDTO create (RatingReq req, Integer userID) throws Exception;
	RatingDTO update(Integer id, RatingReq req, Integer userID) throws Exception;
	void delete (Integer id, Integer userID) throws Exception;
	List<RatingDTO> findByProduct (Integer productID) throws Exception;
}
