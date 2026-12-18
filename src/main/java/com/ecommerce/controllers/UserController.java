package com.ecommerce.controllers;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;


import com.ecommerce.dtos.input.UserReq;
import com.ecommerce.dtos.input.ValidationGroup;
import com.ecommerce.dtos.output.ResponseDTO;
import com.ecommerce.dtos.output.UserDTO;
import com.ecommerce.services.interfaces.IUserServices;

import io.swagger.v3.oas.annotations.security.SecurityRequirements;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.oauth2.jwt.Jwt;
@Slf4j
@RequiredArgsConstructor
@RestController
@RequestMapping("rest/user")
public class UserController {
	
	private final IUserServices userS;
	
	@SecurityRequirements
	@PostMapping("/public/register")
	public ResponseEntity<UserDTO> register(
			@RequestBody(required = true) @Validated(ValidationGroup.Create.class) UserReq req) throws Exception {
			
			UserDTO userDto = userS.register(req);
			return ResponseEntity.status(HttpStatus.CREATED).body(userDto);
		}

	@PatchMapping("/user/update")
	public ResponseEntity<UserDTO> update(
			@AuthenticationPrincipal Jwt jwt, Long id,
			@RequestBody(required = true)  UserReq req) throws Exception{
		
		 Integer userId = jwt.getClaim("userID");
		UserDTO userDto = userS.update(req , userId);
		
		return ResponseEntity.status(HttpStatus.OK).body(userDto); 
	}
	
	@DeleteMapping("/admin/delete/{id}")
	public ResponseEntity<ResponseDTO> delete(@PathVariable (required = true) Integer id) throws Exception {
		userS.delete(id);
		return ResponseEntity.ok(ResponseDTO.builder()
				.msg("delete successful")
				.build()
				);
	}
	
	@GetMapping("/admin/findAll")
	public ResponseEntity<Object> findAll () throws Exception {
		
		return ResponseEntity.ok(userS.findAll());
	}
	
	@GetMapping("/user/findById")
	public ResponseEntity<Object> findById (@RequestParam Integer userID) throws Exception {
		
		return ResponseEntity.ok(userS.findById(userID)); 
	}
	
	
	@GetMapping("/admin/activate")
	public ResponseEntity<ResponseDTO> activate(@RequestParam Integer id)throws Exception {
	   userS.activate(id);
	   
	   return ResponseEntity.ok(ResponseDTO.builder()
			   .msg("activate succesfull")
			   .build()
			   );
	}
	
	@GetMapping("/admin/findAllByActiveFalse")
	public ResponseEntity<Object> findAllByActiveFalse() throws Exception {
		
		return ResponseEntity.ok(userS.findAllByActiveFalse());
	}
	
}
