package com.ecommerce.controllers;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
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
	
	@GetMapping("user/create")
	public ResponseEntity<RatingDTO> create(RatingReq req, @AuthenticationPrincipal(expression = "claims['userID']") Long id) throws Exception {
		RatingDTO rDTO = ratingS.create(req, id.intValue());
		
		return ResponseEntity.status(HttpStatus.CREATED).body(rDTO);
	}
	
	@PatchMapping("/product/admin/update")
	public ResponseEntity<RatingDTO> update (@AuthenticationPrincipal(expression = "claims['userID']") Long id, @RequestBody(required = true)  RatingReq req) throws Exception{
		
		RatingDTO rDTO = ratingS.update(req, id.intValue());
		
		return ResponseEntity.status(HttpStatus.OK).body(rDTO);
	}
	
	@DeleteMapping("/product/admin/delete")
	public ResponseEntity<ResponseDTO> delete (@AuthenticationPrincipal(expression = "claims['userID']") Long userId, @RequestParam Integer id) throws Exception{
		
		ratingS.delete(id, id);
		return ResponseEntity.ok(ResponseDTO.builder()
				.msg("delete successful")
				.build()
				);
	}
	
	@GetMapping("/product/admin/findByProduct")
	public ResponseEntity<Object> findById (@RequestParam Integer id) throws Exception {
		
		return ResponseEntity.ok(ratingS.findByProduct(id));
	}
	
	
}
