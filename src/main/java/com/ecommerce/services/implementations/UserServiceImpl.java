package com.ecommerce.services.implementations;

import java.util.List;

import org.springframework.stereotype.Service;

import com.ecommerce.dtos.input.UserReq;
import com.ecommerce.dtos.output.UserDTO;
import com.ecommerce.services.interfaces.IUserServices;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Service
@Slf4j
@RequiredArgsConstructor
public class UserServiceImpl implements IUserServices{
	
	

	@Override
	public UserDTO register(UserReq req) throws Exception {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public UserDTO update(UserReq req) throws Exception {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public void delete(Integer id) throws Exception {
		// TODO Auto-generated method stub
		
	}

	@Override
	public List<UserDTO> findAll() throws Exception {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public UserDTO findById(Integer id) throws Exception {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public UserDTO findByUsername(String username) throws Exception {
		// TODO Auto-generated method stub
		return null;
	}

}
