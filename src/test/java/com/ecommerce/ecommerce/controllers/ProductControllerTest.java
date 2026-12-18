package com.ecommerce.ecommerce.controllers;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.jwt;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.patch;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import org.junit.jupiter.api.MethodOrderer;
import org.junit.jupiter.api.Order;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestMethodOrder;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.http.MediaType;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.test.web.servlet.MockMvc;

import com.ecommerce.models.Category;
import com.ecommerce.repositories.ICategoryRepository;
import com.ecommerce.services.interfaces.IProductServices;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@SpringBootTest
@AutoConfigureMockMvc
@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
public class ProductControllerTest {

	@Autowired
	private MockMvc mockMvc;

	@Autowired
	private IProductServices productS;

	@Autowired
	private ICategoryRepository categoryR;

	@Test
	@Order(1)
	void createTest() throws Exception {
		Category category = new Category();
		category.setName("Elettronica");
		Integer categoryId = categoryR.save(category).getId();

		mockMvc.perform(post("/rest/product/product/admin/create")
				.with(jwt().jwt(jwt -> jwt.claim("role", "ADMIN"))
						.authorities(new SimpleGrantedAuthority("ROLE_ADMIN")))
				.contentType(MediaType.APPLICATION_JSON)
				.content("""
						{
						    "nome": "Laptop",
						    "descrizione": "Notebook test",
						    "prezzo": 999.99,
						    "productStock": 10,
						    "categoryID": %d
						}
						""".formatted(categoryId)))
			.andExpect(status().isCreated())
			.andExpect(jsonPath("$.nome").value("Laptop"));
	}

	@Test
	@Order(2)
	void updateTest() throws Exception {
		var product = productS.search("Laptop", null, null, null, null)
				.stream()
				.findFirst()
				.orElseThrow();

		mockMvc.perform(patch("/rest/product/product/admin/update")
				.with(jwt().jwt(jwt -> jwt.claim("role", "ADMIN"))
						.authorities(new SimpleGrantedAuthority("ROLE_ADMIN")))
				.contentType(MediaType.APPLICATION_JSON)
				.content("""
						{
						    "id": %d,
						    "nome": "LaptopUpdated",
						    "descrizione": "Notebook aggiornato",
						    "prezzo": 799.99,
						    "productStock": 5,
						    "categoryID": %d
						}
						""".formatted(product.getId(), product.getCategoryId()))
				)
			.andExpect(status().isOk())
			.andExpect(jsonPath("$.nome").value("LaptopUpdated"));
	}

	@Test
	@Order(3)
	void searchTest() throws Exception {
		mockMvc.perform(get("/rest/product/product/admin/search")
				.with(jwt().jwt(jwt -> jwt
						.claim("role", "ADMIN"))
					.authorities(new SimpleGrantedAuthority("ROLE_ADMIN"))))
			.andExpect(status().isOk())
			.andExpect(jsonPath("$").isArray());
	}

	@Test
	@Order(4)
	void findByIdTest() throws Exception {
		Integer productId = productS.search("LaptopUpdated", null, null, null, null)
				.stream()
				.findFirst()
				.orElseThrow()
				.getId();

		mockMvc.perform(get("/rest/product/product/admin/findById")
				.with(jwt().authorities(
						new SimpleGrantedAuthority("ROLE_ADMIN")))
				.param("id", String.valueOf(productId)))
			.andExpect(status().isOk())
			.andExpect(jsonPath("$.nome").value("LaptopUpdated"));
	}

	@Test
	@Order(5)
	void deleteTest() throws Exception {
		Integer productId = productS.search("LaptopUpdated", null, null, null, null)
				.stream()
				.findFirst()
				.orElseThrow()
				.getId();

		mockMvc.perform(delete("/rest/product/product/admin/delete")
				.with(jwt().authorities(
						new SimpleGrantedAuthority("ROLE_ADMIN")))
				.param("id", String.valueOf(productId)))
			.andExpect(status().isOk())
			.andExpect(jsonPath("$.msg").value("delete successful"));

		var saved = productS.findById(productId);
		assertEquals("LaptopUpdated", saved.getName());
		assertFalse(saved.getProductStock() < 0);
	}
}