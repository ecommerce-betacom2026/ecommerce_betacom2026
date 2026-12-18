package com.ecommerce.ecommerce.controllers;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.assertj.core.api.Assertions.assertThat;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.jwt;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.UUID;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.MethodOrderer;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestMethodOrder;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.http.MediaType;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.test.web.servlet.MockMvc;

import com.ecommerce.dtos.input.ProductReq;
import com.ecommerce.dtos.input.RatingReq;
import com.ecommerce.dtos.input.UserReq;
import com.ecommerce.dtos.output.ProductDTO;
import com.ecommerce.dtos.output.RatingDTO;
import com.ecommerce.dtos.output.UserDTO;
import com.ecommerce.models.Category;
import com.ecommerce.repositories.ICategoryRepository;
import com.ecommerce.services.interfaces.IProductServices;
import com.ecommerce.services.interfaces.IRatingServices;
import com.ecommerce.services.interfaces.IUserServices;
import com.fasterxml.jackson.databind.ObjectMapper;

@SpringBootTest
@AutoConfigureMockMvc
@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
public class RatingControllerTest {

    @Autowired
    private MockMvc mockMvc;

    private final ObjectMapper objectMapper = new ObjectMapper();

    @Autowired
    private IUserServices userS;

    @Autowired
    private IProductServices productS;

    @Autowired
    private IRatingServices ratingS;

    @Autowired
    private ICategoryRepository categoryR;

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

    private RatingReq createRatingReq(Integer stars, String comment) {
        RatingReq req = new RatingReq();
        req.setProductID(productId);
        req.setStars(stars);
        req.setComment(comment);
        return req;
    }

    // CREATE
    @Test
    void createTest() throws Exception {

        RatingReq req = createRatingReq(5, "Ottimo prodotto");

        mockMvc.perform(post("/rest/rating/user/create")
                .with(jwt().jwt(jwt -> jwt
                        .claim("userID", userId)
                        .claim("role", "USER"))
                        .authorities(new SimpleGrantedAuthority("ROLE_USER")))
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(req)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").exists())
                .andExpect(jsonPath("$.productId").value(productId))
                .andExpect(jsonPath("$.userId").value(userId))
                .andExpect(jsonPath("$.stars").value(5))
                .andExpect(jsonPath("$.comment").value("Ottimo prodotto"));
    }

    // UPDATE
    @Test
    void updateTest() throws Exception {

        RatingDTO rating = ratingS.create(
                createRatingReq(3, "Recensione iniziale"), userId);

        RatingReq req = new RatingReq();
        req.setStars(5);
        req.setComment("Recensione aggiornata");

        mockMvc.perform(patch("/rest/rating/user/update")
                .param("id", rating.getId().toString())
                .with(jwt().jwt(jwt -> jwt
                        .claim("userID", userId)
                        .claim("role", "USER"))
                        .authorities(new SimpleGrantedAuthority("ROLE_USER")))
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(req)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(rating.getId()))
                .andExpect(jsonPath("$.stars").value(5))
                .andExpect(jsonPath("$.comment").value("Recensione aggiornata"));
    }

    // UPDATE NOT OWNER
    @Test
    void updateNotOwnerTest() throws Exception {

        RatingDTO rating = ratingS.create(
                createRatingReq(3, "Recensione iniziale"), userId);

        String unique = UUID.randomUUID().toString().substring(0, 8);

        UserReq userReq = new UserReq();
        userReq.setUserName("altro_" + unique);
        userReq.setEmail("altro_" + unique + "@test.it");
        userReq.setPassword("Password123!");
        userReq.setBirthDate(LocalDate.of(2000, 1, 1));

        UserDTO anotherUser = userS.register(userReq);

        RatingReq req = new RatingReq();
        req.setStars(1);
        req.setComment("Tentativo modifica");

        mockMvc.perform(patch("/rest/rating/user/update")
                .param("id", rating.getId().toString())
                .with(jwt().jwt(jwt -> jwt
                        .claim("userID", anotherUser.getId())
                        .claim("role", "USER"))
                        .authorities(new SimpleGrantedAuthority("ROLE_USER")))
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(req)))
        		.andExpect(status().isBadRequest());
    }
    // DELETE
    @Test
    void deleteTest() throws Exception {

        RatingDTO rating = ratingS.create(
                createRatingReq(4, "Da eliminare"), userId);

        mockMvc.perform(delete("/rest/rating/user/delete")
                .param("id", rating.getId().toString())
                .with(jwt().jwt(jwt -> jwt
                        .claim("userID", userId)
                        .claim("role", "USER"))
                        .authorities(new SimpleGrantedAuthority("ROLE_USER"))))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.msg").value("delete successful"));

        assertThat(ratingS.findByProduct(productId))
                .noneMatch(r -> r.getId().equals(rating.getId()));
    }

    // DELETE NOT OWNER
    @Test
    void deleteNotOwnerTest() throws Exception {

        RatingDTO rating = ratingS.create(
                createRatingReq(4, "Recensione altrui"), userId);

        String unique = UUID.randomUUID().toString().substring(0, 8);

        UserReq userReq = new UserReq();
        userReq.setUserName("altro_" + unique);
        userReq.setEmail("altro_" + unique + "@test.it");
        userReq.setPassword("Password123!");
        userReq.setBirthDate(LocalDate.of(2000, 1, 1));

        UserDTO anotherUser = userS.register(userReq);

        mockMvc.perform(delete("/rest/rating/user/delete")
                .param("id", rating.getId().toString())
                .with(jwt().jwt(jwt -> jwt
                        .claim("userID", anotherUser.getId())
                        .claim("role", "USER"))
                        .authorities(new SimpleGrantedAuthority("ROLE_USER"))))
        				.andExpect(status().isBadRequest());

        assertThat(ratingS.findByProduct(productId))
                .anyMatch(r -> r.getId().equals(rating.getId()));
    }

    // FIND BY PRODUCT
    @Test
    void findByProductTest() throws Exception {

        ratingS.create(createRatingReq(5, "Prima recensione"), userId);
        ratingS.create(createRatingReq(4, "Seconda recensione"), userId);

        mockMvc.perform(get("/rest/rating/user/findByProduct")
                .param("id", productId.toString())
                .with(jwt().jwt(jwt -> jwt
                        .claim("userID", userId)
                        .claim("role", "USER"))
                        .authorities(new SimpleGrantedAuthority("ROLE_USER"))))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(2))
                .andExpect(jsonPath("$[0].productId").value(productId));
    }
}

