package com.shrutika.testing.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.shrutika.testing.dto.ProductRequest;
import com.shrutika.testing.entity.Product;
import com.shrutika.testing.exception.GlobalExceptionHandler;
import com.shrutika.testing.exception.ProductNotFoundException;
import com.shrutika.testing.service.ProductService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.context.annotation.Import;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.util.List;

import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(ProductController.class)
@Import(GlobalExceptionHandler.class)
class ProductControllerTest {
    @Autowired MockMvc mvc;
    @Autowired ObjectMapper mapper;
    @MockBean ProductService service;

    @Test void createReturns201() throws Exception {
        when(service.create(any())).thenReturn(new Product("Keyboard", 1200));
        mvc.perform(post("/api/products").contentType(MediaType.APPLICATION_JSON)
                .content(mapper.writeValueAsString(new ProductRequest("Keyboard", 1200))))
                .andExpect(status().isCreated()).andExpect(jsonPath("$.name").value("Keyboard"));
    }
    @Test void createRejectsBlankName() throws Exception {
        mvc.perform(post("/api/products").contentType(MediaType.APPLICATION_JSON)
                .content("{\"name\":\" \",\"price\":100}"))
                .andExpect(status().isBadRequest());
        verify(service, never()).create(any());
    }
    @Test void missingProductReturns404() throws Exception {
        when(service.getById(50L)).thenThrow(new ProductNotFoundException(50L));
        mvc.perform(get("/api/products/50")).andExpect(status().isNotFound())
                .andExpect(jsonPath("$.error").value("Product not found with id: 50"));
    }
}
