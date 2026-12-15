package com.ecommerce.controllers;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/rest/user")
public class TestController {

	@GetMapping("/public/ping")
	public ResponseEntity<String> ping() {
		return ResponseEntity.ok("Magari funziona alla prima botta");
	}
	
}
