package com.ecommerce.ecommerce.controllers;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.http.MediaType;
import org.junit.jupiter.api.MethodOrderer;
import org.junit.jupiter.api.Order;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestMethodOrder;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.test.web.servlet.MockMvc;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import com.ecommerce.services.interfaces.IUserServices;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.patch;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.jwt;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@SpringBootTest
@AutoConfigureMockMvc
@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
public class UserControllerTest {

	@Autowired
	private MockMvc mockMvc;
	
	@Autowired
	private IUserServices userS;
	
	@Test
	@Order(1)
	void registerTest() throws Exception {


	    mockMvc.perform(post("/rest/user/public/register")
	            .contentType("application/json")
	            .content("""
	                {
	                    "userName": "mario",
	                    "email": "mario@email.it",
	                    "password": "Password123",
	                    "birthDate": "2000-01-01"
	                }
	                """))
	        .andExpect(status().isCreated())
	    	.andExpect(jsonPath("$.userName").value("mario"));;

	}
	
	@Test
	@Order(2)
	void updateTest() throws Exception {
		
		Integer userId = userS.findAll()
		        .stream()
		        .filter(u -> u.getUserName().equals("mario"))
		        .findFirst()
		        .orElseThrow()
		        .getId(); //recupero l'admin dal db per testarlo 

	    mockMvc.perform(patch("/rest/user/user/update")
	            .with(jwt().jwt(jwt -> jwt.claim("userID", userId)
	            				.claim("role", "ADMIN"))
	            		 .authorities(new SimpleGrantedAuthority("ROLE_ADMIN")))
	            .contentType(MediaType.APPLICATION_JSON)
	            .content("""
	                {
	                    "userName": "marioUpdated",
	                    "email": "marioUpdated@email.it",
	                    "password": "Password123",
	                    "birthDate": "2000-01-01"
	                }
	                """))
	        .andExpect(status().isOk())
	        .andExpect(jsonPath("$.userName").value("marioUpdated"))
	        .andExpect(jsonPath("$.email").value("marioUpdated@email.it"));
	}
	
	@Test
	@Order(7)
	void deleteTest() throws Exception {

	    mockMvc.perform(delete("/rest/user/admin/delete/1")
	            .with(jwt().authorities(
	                    new SimpleGrantedAuthority("ROLE_ADMIN"))))
	        .andExpect(status().isOk())
	        .andExpect(jsonPath("$.msg").value("delete successful"));
	}
	
	@Test
	@Order(4)
	void findAllTest() throws Exception {

	    mockMvc.perform(get("/rest/user/admin/findAll")
	            .with(jwt().jwt(jwt -> jwt
	                    .claim("role", "ADMIN"))
	                .authorities(new SimpleGrantedAuthority("ROLE_ADMIN"))))
	        .andExpect(status().isOk())
	        .andExpect(jsonPath("$").isArray());

	}
	
	@Test
	@Order(5)
	void findByIdTest() throws Exception {

	    mockMvc.perform(get("/rest/user/user/findById")
	            .with(jwt().authorities(
	                    new SimpleGrantedAuthority("ROLE_USER")))
	            .param("userID", "1"))
	        .andExpect(status().isOk())
	        .andExpect(jsonPath("$.userName").value("marioUpdated"));
	}
	
	@Test
	@Order(6)
	void activateTest() throws Exception {

	    mockMvc.perform(get("/rest/user/admin/activate")
	            .with(jwt().authorities(
	                    new SimpleGrantedAuthority("ROLE_ADMIN")))
	            .param("id", "1"))
	        .andExpect(status().isOk())
	        .andExpect(jsonPath("$.msg").value("activate succesfull"));

	}
	
	@Test
	@Order(7)
	void findAllByActiveFalseTest() throws Exception {

	    mockMvc.perform(get("/rest/user/admin/findAllByActiveFalse")
	            .with(jwt().authorities(
	                    new SimpleGrantedAuthority("ROLE_ADMIN"))))
	        .andExpect(status().isOk())
	        .andExpect(jsonPath("$").isArray());

	}
	
}
