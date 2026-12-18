package com.ecommerce.controllers;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.ecommerce.dtos.input.RatingReq;
import com.ecommerce.dtos.output.RatingDTO;
import com.ecommerce.dtos.output.ResponseDTO;
import com.ecommerce.services.interfaces.IRatingServices;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@RestController
@Slf4j
@RequiredArgsConstructor
@RequestMapping("/rest/rating")
public class RatingController {
	
	private final IRatingServices ratingS;
	
	@PostMapping("/user/create")
	public ResponseEntity<RatingDTO> create(
	        @RequestBody RatingReq req,
	        @AuthenticationPrincipal Jwt jwt) throws Exception {

		Integer userId = jwt.getClaim("userID");
		
	    RatingDTO rDTO = ratingS.create(req, userId);

	    return ResponseEntity.status(HttpStatus.CREATED).body(rDTO);
	}
	
	@PatchMapping("/user/update")
	public ResponseEntity<RatingDTO> update ( @RequestParam Integer id,
	        @AuthenticationPrincipal Jwt jwt,
	        @RequestBody RatingReq req) throws Exception{
		
		Integer userId = jwt.getClaim("userID");
		RatingDTO rDTO = ratingS.update(id, req,  userId);
		
		return ResponseEntity.status(HttpStatus.OK).body(rDTO);
	}
	
	@DeleteMapping("/user/delete")
	public ResponseEntity<ResponseDTO> delete (@AuthenticationPrincipal Jwt jwt, @RequestParam Integer id) throws Exception{
		
		Integer userId = jwt.getClaim("userID");
		ratingS.delete(id, userId);
		return ResponseEntity.ok(ResponseDTO.builder()
				.msg("delete successful")
				.build()
				);
	}
	
	@GetMapping("/user/findByProduct")
	public ResponseEntity<Object> findById (@RequestParam Integer id) throws Exception {
		
		return ResponseEntity.ok(ratingS.findByProduct(id));
	}
	
	
}
