package com.ecommerce.controllers;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ecommerce.dtos.input.CategoryReq;
import com.ecommerce.dtos.input.ValidationGroup;
import com.ecommerce.dtos.output.CategoryDTO;
import com.ecommerce.dtos.output.ResponseDTO;
import com.ecommerce.services.interfaces.ICategoryServices;

import io.swagger.v3.oas.annotations.security.SecurityRequirements;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@RequiredArgsConstructor
@RestController
@RequestMapping("rest/category")
public class CategoryController {
	
	private final ICategoryServices catS;
	

		@SecurityRequirements
		@GetMapping("/public/list")
		public ResponseEntity<List<CategoryDTO>> findAll() throws Exception {
			return ResponseEntity.ok(catS.findAll());
		}

		@SecurityRequirements
		@GetMapping("/public/getById/{categoryID}")
		public ResponseEntity<CategoryDTO> findById(
				@PathVariable(required = true) Integer categoryID) throws Exception {
			return ResponseEntity.ok(catS.findById(categoryID));
		}

		//admin

		@PostMapping("/admin/create")
		public ResponseEntity<CategoryDTO> create(
				@RequestBody(required = true) @Validated(ValidationGroup.Create.class) CategoryReq req) throws Exception {

			CategoryDTO categoryDTO = catS.create(req);
			return ResponseEntity.status(HttpStatus.CREATED).body(categoryDTO);
		}

		@PatchMapping("/admin/update")
		public ResponseEntity<CategoryDTO> update(
				@RequestBody(required = true) @Validated(ValidationGroup.Update.class) CategoryReq req) throws Exception {

			return ResponseEntity.ok(catS.update(req));
		}

		@DeleteMapping("/admin/delete/{categoryID}")
		public ResponseEntity<ResponseDTO> delete(
				@PathVariable(required = true) Integer categoryID) throws Exception {

			catS.delete(categoryID);
			return ResponseEntity.ok(ResponseDTO.builder()
					.msg("categoria eliminata")
					.build());
		}

}
