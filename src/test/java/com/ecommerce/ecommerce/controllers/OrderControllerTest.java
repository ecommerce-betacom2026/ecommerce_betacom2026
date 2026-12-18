package com.ecommerce.ecommerce.controllers;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.jwt;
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

import com.ecommerce.services.interfaces.IUserServices;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@SpringBootTest
@AutoConfigureMockMvc
@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
public class OrderControllerTest {

	@Autowired
	private MockMvc mockMvc;

	@Autowired
	private IUserServices userS;

	@Test
	@Order(1)
	void createOrderTest() throws Exception {

		Integer userId = userS.findAll()
				.stream()
				.filter(u -> u.getUserName().equals("mario"))
				.findFirst()
				.orElseThrow()
				.getId(); //recupero luser dal db per testarlo

		mockMvc.perform(post("/rest/order/user/create")
				.with(jwt().jwt(jwt -> jwt.claim("userID", userId)
								.claim("role", "USER"))
						.authorities(new SimpleGrantedAuthority("ROLE_USER")))
				.contentType(MediaType.APPLICATION_JSON)
				.content("""
					{
					    "address": "Via Roma 1, Milano"
					}
					"""))
				.andExpect(status().isCreated())
				.andExpect(jsonPath("$.address").value("Via Roma 1, Milano"))
				.andExpect(jsonPath("$.status").value("PENDING"));
	}

	@Test
	@Order(2)
	void findMyOrdersTest() throws Exception {

		Integer userId = userS.findAll()
				.stream()
				.filter(u -> u.getUserName().equals("mario"))
				.findFirst()
				.orElseThrow()
				.getId();

		mockMvc.perform(get("/rest/order/user/list")
				.with(jwt().jwt(jwt -> jwt.claim("userID", userId)
								.claim("role", "USER"))
						.authorities(new SimpleGrantedAuthority("ROLE_USER"))))
				.andExpect(status().isOk())
				.andExpect(jsonPath("$").isArray());
	}

	@Test
	@Order(3)
	void findByIdTest() throws Exception {

		Integer userId = userS.findAll()
				.stream()
				.filter(u -> u.getUserName().equals("mario"))
				.findFirst()
				.orElseThrow()
				.getId();

		mockMvc.perform(get("/rest/order/user/getById/1")
				.with(jwt().jwt(jwt -> jwt.claim("userID", userId)
								.claim("role", "USER"))
						.authorities(new SimpleGrantedAuthority("ROLE_USER"))))
				.andExpect(status().isOk())
				.andExpect(jsonPath("$.id").value(1));
	}

	@Test
	@Order(4)
	void findAllTest() throws Exception {

		mockMvc.perform(get("/rest/order/admin/list")
				.with(jwt().jwt(jwt -> jwt
						.claim("role", "ADMIN"))
						.authorities(new SimpleGrantedAuthority("ROLE_ADMIN"))))
				.andExpect(status().isOk())
				.andExpect(jsonPath("$").isArray());
	}

	@Test
	@Order(5)
	void updateStatusTest() throws Exception {

		mockMvc.perform(patch("/rest/order/admin/updateStatus/1")
				.with(jwt().authorities(
						new SimpleGrantedAuthority("ROLE_ADMIN")))
				.param("status", "SHIPPED"))
				.andExpect(status().isOk())
				.andExpect(jsonPath("$.status").value("SHIPPED"));
	}

	@Test
	@Order(6)
	void cancelOrderTest() throws Exception {

		Integer userId = userS.findAll()
				.stream()
				.filter(u -> u.getUserName().equals("mario"))
				.findFirst()
				.orElseThrow()
				.getId();

		mockMvc.perform(patch("/rest/order/user/cancel/2")
				.with(jwt().jwt(jwt -> jwt.claim("userID", userId)
								.claim("role", "USER"))
						.authorities(new SimpleGrantedAuthority("ROLE_USER"))))
				.andExpect(status().isOk())
				.andExpect(jsonPath("$.msg").value("ordine cancellato"));
	}
}