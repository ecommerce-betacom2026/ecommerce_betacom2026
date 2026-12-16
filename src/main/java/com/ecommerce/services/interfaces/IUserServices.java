package com.ecommerce.services.interfaces;

import java.util.List;

import com.ecommerce.dtos.input.UserReq;
import com.ecommerce.dtos.output.MeDTO;
import com.ecommerce.dtos.output.UserDTO;

public interface IUserServices {
	UserDTO register(UserReq req) throws Exception;
	UserDTO update(UserReq req, Integer userID) throws Exception;
	void delete(Integer id) throws Exception;
	List<UserDTO> findAll() throws Exception;
	List<UserDTO> findAllByActiveFalse() throws Exception;
	UserDTO findById(Integer id) throws Exception;
	UserDTO findByUsername(String username) throws Exception;
	void activate(Integer id) throws Exception;
	MeDTO me (Integer id) throws Exception;
}
