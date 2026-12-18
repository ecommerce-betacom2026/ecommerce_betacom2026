package com.ecommerce.ecommerce.controllers;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.jwt;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.UUID;

import org.junit.jupiter.api.BeforeEach;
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

import com.ecommerce.dtos.input.CartItemReq;
import com.ecommerce.dtos.input.OrderReq;
import com.ecommerce.dtos.input.ProductReq;
import com.ecommerce.dtos.input.UserReq;
import com.ecommerce.dtos.output.OrderDTO;
import com.ecommerce.dtos.output.ProductDTO;
import com.ecommerce.dtos.output.UserDTO;
import com.ecommerce.models.Category;
import com.ecommerce.repositories.ICartRepository;
import com.ecommerce.repositories.ICategoryRepository;
import com.ecommerce.services.interfaces.ICartServices;
import com.ecommerce.services.interfaces.IOrderServices;
import com.ecommerce.services.interfaces.IProductServices;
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

	@Autowired
	private IProductServices productS;

	@Autowired
	private ICartServices cartS;
	
	@Autowired
	private ICartRepository cartR;

	@Autowired
	private ICategoryRepository categoryR;

	@Autowired
	private IOrderServices orderS;

	private Integer userId;
	private Integer productId;
	private Integer orderId;

	@BeforeEach
	void setUp() throws Exception {

	    String unique = UUID.randomUUID().toString().substring(0, 8);

	    // CREAZIONE UTENTE
	    UserReq userReq = new UserReq();
	    userReq.setUserName("mario_" + unique);
	    userReq.setEmail("mario_" + unique + "@test.it");
	    userReq.setPassword("Password123!");
	    userReq.setBirthDate(LocalDate.of(2000, 1, 1));

	    UserDTO user = userS.register(userReq);
	    userId = user.getId();

	    // CREAZIONE CATEGORIA
	    Category category = new Category();
	    category.setName("Categoria_" + unique);

	    Category savedCategory = categoryR.save(category);

	    // CREAZIONE PRODOTTO
	    ProductReq productReq = new ProductReq();
	    productReq.setName("Laptop_" + unique);
	    productReq.setDescription("Notebook test");
	    productReq.setPrice(new BigDecimal("999.99"));
	    productReq.setProductStock(10);
	    productReq.setCategoryID(savedCategory.getId());

	    ProductDTO product = productS.create(productReq);
	    productId = product.getId();

	    // AGGIUNTA PRODOTTO AL CARRELLO
	    CartItemReq cartItemReq = new CartItemReq();
	    cartItemReq.setProductID(productId);
	    cartItemReq.setQuantity(2);

	    cartS.addProduct(cartItemReq, userId);
	    
	    //DEBUG per controllare che il carrello sia associato all'utente
	    var cart = cartR.findByUserId(userId);
	    log.info("CARRELLO TEST: {}", cart);
	    
	    //Creazione ordine per test delete
	    OrderReq orderReq = new OrderReq();
	    orderReq.setAddress("Via Roma 1, Milano");

	    OrderDTO order = orderS.createOrder(orderReq, userId);
	    orderId = order.getId();
	}
	
	@Test
	@Order(1)
	void createOrderTest() throws Exception {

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
		
		mockMvc.perform(patch("/rest/order/user/cancel/" + orderId)
				.with(jwt().jwt(jwt -> jwt.claim("userID", userId)
								.claim("role", "USER"))
						.authorities(new SimpleGrantedAuthority("ROLE_USER"))))
				.andExpect(status().isOk())
				.andExpect(jsonPath("$.msg").value("ordine cancellato"));
	}
}