package com.ecommerce.controllers;

import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


import com.ecommerce.dtos.input.UserReq;
import com.ecommerce.dtos.input.ValidationGroup;
import com.ecommerce.dtos.output.ResponseDTO;
import com.ecommerce.services.interfaces.IUserServices;

import io.swagger.v3.oas.annotations.security.SecurityRequirements;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@RequiredArgsConstructor
@RestController
@RequestMapping("rest/user")
public class UserController {
	
	private final IUserServices userS;
	
	@SecurityRequirements
	@PostMapping("/public/create")
	public ResponseEntity<ResponseDTO> create(
			@RequestBody(required = true) @Validated(ValidationGroup.Create.class) UserReq req) throws Exception {
			ResponseDTO r = new ResponseDTO();
			
			userS.register(req);
			return ResponseEntity.ok(ResponseDTO.builder()
				.msg("create sucessfull")
				.build()
				);
		}

}
