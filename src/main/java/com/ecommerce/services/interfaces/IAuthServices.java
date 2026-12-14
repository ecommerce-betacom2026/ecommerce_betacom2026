package com.ecommerce.services.interfaces;

import com.ecommerce.dtos.input.LoginReq;
import com.ecommerce.dtos.output.LoginDTO;
import com.ecommerce.dtos.output.LoginResult;

public interface IAuthServices {

	LoginResult login(LoginReq req) throws Exception;
	LoginDTO refresh(String refreshToken);
}
