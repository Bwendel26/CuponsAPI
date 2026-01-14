package com.brunoFernandes.CuponsAPI.presentation.controller;

import com.brunoFernandes.CuponsAPI.domain.model.Coupon;
import com.brunoFernandes.CuponsAPI.domain.model.CouponCode;
import com.brunoFernandes.CuponsAPI.domain.model.CouponStatus;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.UUID;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(CouponController.class)
@DisplayName("CouponController Tests")
class CouponControllerTest {

    @Autowired
    private MockMvc mockMvc;

    private ObjectMapper objectMapper;

    @BeforeEach
    void setUp() {
        objectMapper = new ObjectMapper();
        objectMapper.registerModule(new JavaTimeModule());
    }

    @Nested
    @DisplayName("POST /api/v1/ - Create Coupon")
    class CreateCouponEndpointTests {

        @Test
        @DisplayName("Should return 201 CREATED when creating coupon")
        void shouldReturnCreatedWhenCreatingCoupon() throws Exception {
            Coupon coupon = new Coupon();
            coupon.setCode(new CouponCode("ABC123"));
            coupon.setDescription("Test coupon");
            coupon.setDiscountValue(BigDecimal.valueOf(10.00));
            coupon.setExpirationDate(LocalDate.now().plusDays(30));
            coupon.setStatus(CouponStatus.ACTIVE);
            coupon.setPublished(false);

            String requestBody = """
                {
                    "code": {"value": "ABC123"},
                    "description": "Test coupon",
                    "discountValue": 10.00,
                    "expirationDate": "%s",
                    "status": "ACTIVE",
                    "published": false
                }
                """.formatted(LocalDate.now().plusDays(30));

            mockMvc.perform(post("/api/v1/")
                            .contentType(MediaType.APPLICATION_JSON)
                            .content(requestBody))
                    .andExpect(status().isCreated());
        }

        @Test
        @DisplayName("Should return coupon in response body")
        void shouldReturnCouponInResponseBody() throws Exception {
            String requestBody = """
                {
                    "code": {"value": "XYZ789"},
                    "description": "Another coupon",
                    "discountValue": 15.50,
                    "expirationDate": "%s",
                    "status": "ACTIVE",
                    "published": true
                }
                """.formatted(LocalDate.now().plusDays(60));

            mockMvc.perform(post("/api/v1/")
                            .contentType(MediaType.APPLICATION_JSON)
                            .content(requestBody))
                    .andExpect(status().isCreated())
                    .andExpect(jsonPath("$.description").value("Another coupon"))
                    .andExpect(jsonPath("$.discountValue").value(15.50))
                    .andExpect(jsonPath("$.status").value("ACTIVE"))
                    .andExpect(jsonPath("$.published").value(true));
        }
    }

    @Nested
    @DisplayName("PUT /api/v1/ - Update Coupon")
    class UpdateCouponEndpointTests {

        @Test
        @DisplayName("Should return 200 OK when updating coupon")
        void shouldReturnOkWhenUpdatingCoupon() throws Exception {
            String requestBody = """
                {
                    "code": {"value": "UPD123"},
                    "description": "Updated coupon",
                    "discountValue": 20.00,
                    "expirationDate": "%s",
                    "status": "ACTIVE",
                    "published": true
                }
                """.formatted(LocalDate.now().plusDays(30));

            mockMvc.perform(put("/api/v1/")
                            .contentType(MediaType.APPLICATION_JSON)
                            .content(requestBody))
                    .andExpect(status().isOk());
        }

        @Test
        @DisplayName("Should return updated coupon in response body")
        void shouldReturnUpdatedCouponInResponseBody() throws Exception {
            String requestBody = """
                {
                    "code": {"value": "MOD456"},
                    "description": "Modified coupon",
                    "discountValue": 25.00,
                    "expirationDate": "%s",
                    "status": "DELETED",
                    "published": false
                }
                """.formatted(LocalDate.now().plusDays(90));

            mockMvc.perform(put("/api/v1/")
                            .contentType(MediaType.APPLICATION_JSON)
                            .content(requestBody))
                    .andExpect(status().isOk())
                    .andExpect(jsonPath("$.description").value("Modified coupon"))
                    .andExpect(jsonPath("$.discountValue").value(25.00))
                    .andExpect(jsonPath("$.status").value("DELETED"))
                    .andExpect(jsonPath("$.published").value(false));
        }
    }

    @Nested
    @DisplayName("Content-Type validation tests")
    class ContentTypeTests {

        @Test
        @DisplayName("Should return 415 when content type is not JSON for POST")
        void shouldReturn415WhenContentTypeIsNotJsonForPost() throws Exception {
            mockMvc.perform(post("/api/v1/")
                            .contentType(MediaType.TEXT_PLAIN)
                            .content("plain text"))
                    .andExpect(status().isUnsupportedMediaType());
        }

        @Test
        @DisplayName("Should return 415 when content type is not JSON for PUT")
        void shouldReturn415WhenContentTypeIsNotJsonForPut() throws Exception {
            mockMvc.perform(put("/api/v1/")
                            .contentType(MediaType.TEXT_PLAIN)
                            .content("plain text"))
                    .andExpect(status().isUnsupportedMediaType());
        }
    }

    @Nested
    @DisplayName("Invalid request body tests")
    class InvalidRequestBodyTests {

        @Test
        @DisplayName("Should return 400 when request body is empty for POST")
        void shouldReturn400WhenBodyIsEmptyForPost() throws Exception {
            mockMvc.perform(post("/api/v1/")
                            .contentType(MediaType.APPLICATION_JSON)
                            .content(""))
                    .andExpect(status().isBadRequest());
        }

        @Test
        @DisplayName("Should return 400 when request body is invalid JSON for POST")
        void shouldReturn400WhenBodyIsInvalidJsonForPost() throws Exception {
            mockMvc.perform(post("/api/v1/")
                            .contentType(MediaType.APPLICATION_JSON)
                            .content("{invalid json}"))
                    .andExpect(status().isBadRequest());
        }
    }
}
