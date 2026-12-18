package com.ecommerce.controllers;

import java.math.BigDecimal;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.ecommerce.dtos.input.ProductReq;
import com.ecommerce.dtos.output.ProductDTO;
import com.ecommerce.dtos.output.ResponseDTO;
import com.ecommerce.services.interfaces.IProductServices;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@RequiredArgsConstructor
@RestController
@RequestMapping("rest/product")
public class ProductController {

	private final IProductServices productS;
	
	@PostMapping("/product/admin/create")
	public ResponseEntity<ProductDTO> create (@RequestBody(required = true)  ProductReq req) throws Exception{
		
		ProductDTO pDTO = productS.create(req);
		return ResponseEntity.status(HttpStatus.OK).body(pDTO);
	}
	
	@PatchMapping("/product/admin/update")
	public ResponseEntity<ProductDTO> update (@RequestBody(required = true)  ProductReq req) throws Exception{
		
		ProductDTO pDTO = productS.update(req);
		return ResponseEntity.status(HttpStatus.OK).body(pDTO);
	}
	
	@DeleteMapping("/product/admin/delete")
	public ResponseEntity<ResponseDTO> delete (@RequestParam Integer id) throws Exception{
		
		productS.delete(id);
		return ResponseEntity.ok(ResponseDTO.builder()
				.msg("delete successful")
				.build()
				);
	}
	
	@GetMapping("/product/admin/search")
	public ResponseEntity<Object> search (@RequestParam(required = false) String name,
										  @RequestParam(required = false) String description,
										  @RequestParam(required = false) Integer categoryID,
										  @RequestParam(required = false) BigDecimal price,
										  @RequestParam(required = false) Boolean inStock) throws Exception {
		
		return ResponseEntity.ok(productS.search(name, description, categoryID, price, inStock));
	}
	
	@GetMapping("/product/admin/findById")
	public ResponseEntity<Object> findById (@RequestParam Integer id) throws Exception {
		
		return ResponseEntity.ok(productS.findById(id));
	}
	
	
}
