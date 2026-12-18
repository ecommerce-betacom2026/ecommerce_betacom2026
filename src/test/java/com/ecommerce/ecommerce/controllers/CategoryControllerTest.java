package com.ecommerce.ecommerce.controllers;

import static org.hamcrest.Matchers.*;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.jwt;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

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
import org.springframework.test.web.servlet.request.RequestPostProcessor;

import com.ecommerce.models.Category;
import com.ecommerce.repositories.ICategoryRepository;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@SpringBootTest
@AutoConfigureMockMvc
@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
public class CategoryControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ICategoryRepository categoryR;

    private Integer categoryId;
    private String categoryName;

    @BeforeEach
    void setUp() {

        String unique = UUID.randomUUID().toString().substring(0, 8);

        categoryName = "Categoria_" + unique;

        Category category = new Category();
        category.setName(categoryName);
        category.setActive(true);

        Category saved = categoryR.save(category);

        categoryId = saved.getId();
    }

    private RequestPostProcessor admin() {
        return jwt()
                .authorities(new SimpleGrantedAuthority("ROLE_ADMIN"));
    }

    @Test
    @Order(1)
    void findAllTest() throws Exception {

        mockMvc.perform(get("/rest/category/public/list"))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$").isArray())
            .andExpect(jsonPath("$", hasSize(greaterThan(0))));
    }

    @Test
    @Order(2)
    void findByIdTest() throws Exception {

        mockMvc.perform(get("/rest/category/public/getById/" + categoryId))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.id").value(categoryId))
            .andExpect(jsonPath("$.name").value(categoryName));
    }

    @Test
    @Order(3)
    void createTest() throws Exception {

        String unique = UUID.randomUUID().toString().substring(0, 8);
        String newName = "NuovaCategoria_" + unique;

        mockMvc.perform(post("/rest/category/admin/create")
                .with(admin())
                .contentType(MediaType.APPLICATION_JSON)
                .content("""
                    {
                        "name": "%s"
                    }
                    """.formatted(newName)))
            .andExpect(status().isCreated())
            .andExpect(jsonPath("$.id").exists())
            .andExpect(jsonPath("$.name").value(newName));
    }

    @Test
    @Order(4)
    void updateTest() throws Exception {

        String updatedName = "CategoriaModificata";

        mockMvc.perform(patch("/rest/category/admin/update")
                .with(admin())
                .contentType(MediaType.APPLICATION_JSON)
                .content("""
                    {
                        "id": %d,
                        "name": "%s"
                    }
                    """.formatted(categoryId, updatedName)))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.id").value(categoryId))
            .andExpect(jsonPath("$.name").value(updatedName));
    }

    @Test
    @Order(5)
    void deleteTest() throws Exception {

        mockMvc.perform(delete("/rest/category/admin/delete/" + categoryId)
                .with(admin()))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.msg").value("categoria eliminata"));
    }
}

