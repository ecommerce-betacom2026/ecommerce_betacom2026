package com.ecommerce.ecommerce.controllers;

import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.jwt;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.UUID;

import static org.hamcrest.Matchers.closeTo;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.patch;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;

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
import org.springframework.test.web.servlet.request.RequestPostProcessor;

import com.ecommerce.dtos.input.CartItemReq;
import com.ecommerce.dtos.input.OrderReq;
import com.ecommerce.dtos.input.ProductReq;
import com.ecommerce.dtos.input.UserReq;
import com.ecommerce.dtos.output.OrderDTO;
import com.ecommerce.dtos.output.ProductDTO;
import com.ecommerce.dtos.output.UserDTO;
import com.ecommerce.models.Category;
import com.ecommerce.repositories.ICategoryRepository;
import com.ecommerce.services.interfaces.ICartServices;
import com.ecommerce.services.interfaces.IOrderServices;
import com.ecommerce.services.interfaces.IProductServices;
import com.ecommerce.services.interfaces.IUserServices;
import com.fasterxml.jackson.databind.ObjectMapper;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@SpringBootTest
@AutoConfigureMockMvc
@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
public class CartControllerTest {

	@Autowired
	private MockMvc mockMvc;

	@Autowired
	private IUserServices userS;

	@Autowired
	private IProductServices productS;
	
	@Autowired
    private ICategoryRepository categoryR;
	
	@Autowired
	private ICartServices cartS;

	@Autowired
	private IOrderServices orderS;

	private Integer orderId;
	
	private final ObjectMapper objectMapper = new ObjectMapper();
	private Integer userId;
    private Integer productId;
	
	 @BeforeEach
	    void setUp() throws Exception {
		 String unique = UUID.randomUUID().toString().substring(0, 8); 
		 
		// Creo utente
	        UserReq userReq = new UserReq();
	        userReq.setUserName("mario_" + unique);
	        userReq.setEmail("mario_" + unique + "@test.it");
	        userReq.setPassword("Password123!");
	        userReq.setBirthDate(LocalDate.of(2000, 1, 1));
	        UserDTO user = userS.register(userReq);
	        userId = user.getId();
	        
	     // Creo categoria
	        Category category = new Category();
	        category.setName("Categoria_" + unique);
	        category.setActive(true);
	        Category savedCategory = categoryR.save(category);
	        
	     // Creo prodotto
	        ProductReq productReq = new ProductReq();
	        productReq.setName("Prodotto_" + unique);
	        productReq.setDescription("Prodotto per test");
	        productReq.setPrice(new BigDecimal("19.99"));
	        productReq.setProductStock(10);
	        productReq.setCategoryID(savedCategory.getId());
	        ProductDTO product = productS.create(productReq);
	        productId = product.getId();

	 }
	 
	 private RequestPostProcessor user() {
			return jwt().jwt(jwt -> jwt.claim("userID", userId))
					.authorities(new SimpleGrantedAuthority("ROLE_USER"));
		}
	
	
	private String body(int quantity) throws Exception {
		return """
				{
				    "productID": %d,
				    "quantity": %d
				}
				""".formatted(productId, quantity);
	}	
	
	// riprende il prezzo dell item
	private BigDecimal price(Integer id) throws Exception {
	    return productS.findById(id).getPrice();
	}

	// expected(2) calcola price × 2 partendo dal prezzo letto dal db e lo converte in double.
	private double expected( Integer id, int quantity) throws Exception {
	    return price(id).multiply(BigDecimal.valueOf(quantity)).doubleValue();
	}
	
	
	@Test
	@Order(1)
	void addProductTest() throws Exception {
	    mockMvc.perform(post("/rest/cart/user/addProduct")
	            .with(user())
	            .contentType(MediaType.APPLICATION_JSON)
	            .content(body(1)))
	        .andExpect(status().isCreated())
	        .andExpect(jsonPath("$.cartItems[0].quantity").value(1))
	        .andExpect(jsonPath("$.cartItems[0].product.id").value(productId))
	        .andExpect(jsonPath("$.cartItems[0].subtotal").value(closeTo(expected(productId, 1), 0.001)))
	        .andExpect(jsonPath("$.total").value(closeTo(expected(productId, 1),  0.001)));
	}
		
	/*
	 * Il BigDecimal nel JSON diventa un numero come 20.0 o 20.00, e jsonPath lo legge come Double.
	 *  Un confronto esatto tra Double può fallire per differenze di scala o di arrotondamento, ad esempio 19.99 * 3 che dà 59.97 o 59.970000000000006. 
	 *  Con closeTo queste differenze minime non rompono il test.	
	 */
	
	
	@Test
	@Order(2)
	void getMyCartTest() throws Exception {
		
		CartItemReq req = new CartItemReq();
	    req.setProductID(productId);
	    req.setQuantity(1);

	    cartS.addProduct(req, userId);
		
		
	    mockMvc.perform(get("/rest/cart/user/getMyCart").with(user()))
	        .andExpect(status().isOk())
	        .andExpect(jsonPath("$.cartItems").isArray())
	        .andExpect(jsonPath("$.cartItems[0].product.id").value(productId));
	}
	
	@Test
	@Order(3)
	void updateQuantityTest() throws Exception {

	    CartItemReq req = new CartItemReq();
	    req.setProductID(productId);
	    req.setQuantity(1);

	    cartS.addProduct(req, userId);

	    // Recupera l'id del CartItem dal carrello
	    Integer cartItemId = cartS.getMyCart(userId)
	            .getCartItems().get(0).getId();

	    mockMvc.perform(patch("/rest/cart/user/updateQuantity")
	            .with(user())
	            .contentType(MediaType.APPLICATION_JSON)
	            .content("""
	                {
	                    "id": %d,
	                    "productID": %d,
	                    "quantity": 5
	                }
	                """.formatted(cartItemId, productId)))
	        .andExpect(status().isOk())
	        .andExpect(jsonPath("$.cartItems[0].quantity").value(5));
	}
	
	@Test
	@Order(4)
	void removeProductTest() throws Exception {
	    CartItemReq req = new CartItemReq();
	    req.setProductID(productId);
	    req.setQuantity(1);

	    cartS.addProduct(req, userId);
		
	    mockMvc.perform(delete("/rest/cart/user/removeProduct/" + req.getProductID())
	            .with(user()))
	        .andExpect(status().isOk())
	        .andExpect(jsonPath("$.cartItems").isEmpty());
	}
	
	@Test
	@Order(5)
	void clearCartTest() throws Exception {
	    mockMvc.perform(post("/rest/cart/user/addProduct")
	            .with(user())
	            .contentType(MediaType.APPLICATION_JSON)
	            .content(body(1)))
	        .andExpect(status().isCreated());

	    mockMvc.perform(delete("/rest/cart/user/clear").with(user()))
	        .andExpect(status().isOk())
	        .andExpect(jsonPath("$.cartItems").isEmpty());
	}
}
