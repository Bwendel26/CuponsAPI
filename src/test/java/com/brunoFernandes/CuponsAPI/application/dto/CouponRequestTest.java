package com.brunoFernandes.CuponsAPI.application.dto;

import jakarta.validation.ConstraintViolation;
import jakarta.validation.Validation;
import jakarta.validation.Validator;
import jakarta.validation.ValidatorFactory;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("CouponRequest DTO Validation Tests")
class CouponRequestTest {

    private static Validator validator;

    @BeforeAll
    static void setUpValidator() {
        ValidatorFactory factory = Validation.buildDefaultValidatorFactory();
        validator = factory.getValidator();
    }

    @Nested
    @DisplayName("Valid request tests")
    class ValidRequestTests {

        @Test
        @DisplayName("Should pass validation with all valid fields")
        void shouldPassValidationWithValidFields() {
            CouponRequest request = new CouponRequest(
                    "ABC123",
                    "Valid description",
                    BigDecimal.valueOf(10.00),
                    LocalDate.now().plusDays(30)
            );

            Set<ConstraintViolation<CouponRequest>> violations = validator.validate(request);

            assertTrue(violations.isEmpty());
        }

        @Test
        @DisplayName("Should pass validation with minimum discount value")
        void shouldPassValidationWithMinimumDiscount() {
            CouponRequest request = new CouponRequest(
                    "ABC123",
                    "Valid description",
                    BigDecimal.valueOf(0.5),
                    LocalDate.now().plusDays(1)
            );

            Set<ConstraintViolation<CouponRequest>> violations = validator.validate(request);

            assertTrue(violations.isEmpty());
        }
    }

    @Nested
    @DisplayName("Code validation tests")
    class CodeValidationTests {

        @Test
        @DisplayName("Should fail validation when code is null")
        void shouldFailWhenCodeIsNull() {
            CouponRequest request = new CouponRequest(
                    null,
                    "Valid description",
                    BigDecimal.valueOf(10.00),
                    LocalDate.now().plusDays(30)
            );

            Set<ConstraintViolation<CouponRequest>> violations = validator.validate(request);

            assertFalse(violations.isEmpty());
            assertTrue(violations.stream()
                    .anyMatch(v -> v.getMessage().equals("code is required!")));
        }

        @Test
        @DisplayName("Should fail validation when code is empty")
        void shouldFailWhenCodeIsEmpty() {
            CouponRequest request = new CouponRequest(
                    "",
                    "Valid description",
                    BigDecimal.valueOf(10.00),
                    LocalDate.now().plusDays(30)
            );

            Set<ConstraintViolation<CouponRequest>> violations = validator.validate(request);

            assertFalse(violations.isEmpty());
            assertTrue(violations.stream()
                    .anyMatch(v -> v.getMessage().equals("code is required!")));
        }

        @Test
        @DisplayName("Should fail validation when code is blank")
        void shouldFailWhenCodeIsBlank() {
            CouponRequest request = new CouponRequest(
                    "   ",
                    "Valid description",
                    BigDecimal.valueOf(10.00),
                    LocalDate.now().plusDays(30)
            );

            Set<ConstraintViolation<CouponRequest>> violations = validator.validate(request);

            assertFalse(violations.isEmpty());
            assertTrue(violations.stream()
                    .anyMatch(v -> v.getMessage().equals("code is required!")));
        }
    }

    @Nested
    @DisplayName("Description validation tests")
    class DescriptionValidationTests {

        @Test
        @DisplayName("Should fail validation when description is null")
        void shouldFailWhenDescriptionIsNull() {
            CouponRequest request = new CouponRequest(
                    "ABC123",
                    null,
                    BigDecimal.valueOf(10.00),
                    LocalDate.now().plusDays(30)
            );

            Set<ConstraintViolation<CouponRequest>> violations = validator.validate(request);

            assertFalse(violations.isEmpty());
            assertTrue(violations.stream()
                    .anyMatch(v -> v.getMessage().equals("description is required!")));
        }

        @Test
        @DisplayName("Should fail validation when description is empty")
        void shouldFailWhenDescriptionIsEmpty() {
            CouponRequest request = new CouponRequest(
                    "ABC123",
                    "",
                    BigDecimal.valueOf(10.00),
                    LocalDate.now().plusDays(30)
            );

            Set<ConstraintViolation<CouponRequest>> violations = validator.validate(request);

            assertFalse(violations.isEmpty());
            assertTrue(violations.stream()
                    .anyMatch(v -> v.getMessage().equals("description is required!")));
        }

        @Test
        @DisplayName("Should fail validation when description is blank")
        void shouldFailWhenDescriptionIsBlank() {
            CouponRequest request = new CouponRequest(
                    "ABC123",
                    "   ",
                    BigDecimal.valueOf(10.00),
                    LocalDate.now().plusDays(30)
            );

            Set<ConstraintViolation<CouponRequest>> violations = validator.validate(request);

            assertFalse(violations.isEmpty());
            assertTrue(violations.stream()
                    .anyMatch(v -> v.getMessage().equals("description is required!")));
        }
    }

    @Nested
    @DisplayName("Discount value validation tests")
    class DiscountValueValidationTests {

        @Test
        @DisplayName("Should fail validation when discount value is null")
        void shouldFailWhenDiscountValueIsNull() {
            CouponRequest request = new CouponRequest(
                    "ABC123",
                    "Valid description",
                    null,
                    LocalDate.now().plusDays(30)
            );

            Set<ConstraintViolation<CouponRequest>> violations = validator.validate(request);

            assertFalse(violations.isEmpty());
            assertTrue(violations.stream()
                    .anyMatch(v -> v.getMessage().equals("Discount value is required!")));
        }

        @Test
        @DisplayName("Should fail validation when discount value is less than 0.5")
        void shouldFailWhenDiscountValueIsLessThanMinimum() {
            CouponRequest request = new CouponRequest(
                    "ABC123",
                    "Valid description",
                    BigDecimal.valueOf(0.4),
                    LocalDate.now().plusDays(30)
            );

            Set<ConstraintViolation<CouponRequest>> violations = validator.validate(request);

            assertFalse(violations.isEmpty());
            assertTrue(violations.stream()
                    .anyMatch(v -> v.getMessage().equals("Discount value must be at least 0.5")));
        }

        @Test
        @DisplayName("Should fail validation when discount value is zero")
        void shouldFailWhenDiscountValueIsZero() {
            CouponRequest request = new CouponRequest(
                    "ABC123",
                    "Valid description",
                    BigDecimal.ZERO,
                    LocalDate.now().plusDays(30)
            );

            Set<ConstraintViolation<CouponRequest>> violations = validator.validate(request);

            assertFalse(violations.isEmpty());
            assertTrue(violations.stream()
                    .anyMatch(v -> v.getMessage().equals("Discount value must be at least 0.5")));
        }

        @Test
        @DisplayName("Should fail validation when discount value is negative")
        void shouldFailWhenDiscountValueIsNegative() {
            CouponRequest request = new CouponRequest(
                    "ABC123",
                    "Valid description",
                    BigDecimal.valueOf(-5.00),
                    LocalDate.now().plusDays(30)
            );

            Set<ConstraintViolation<CouponRequest>> violations = validator.validate(request);

            assertFalse(violations.isEmpty());
            assertTrue(violations.stream()
                    .anyMatch(v -> v.getMessage().equals("Discount value must be at least 0.5")));
        }
    }

    @Nested
    @DisplayName("Expiration date validation tests")
    class ExpirationDateValidationTests {

        @Test
        @DisplayName("Should fail validation when expiration date is null")
        void shouldFailWhenExpirationDateIsNull() {
            CouponRequest request = new CouponRequest(
                    "ABC123",
                    "Valid description",
                    BigDecimal.valueOf(10.00),
                    null
            );

            Set<ConstraintViolation<CouponRequest>> violations = validator.validate(request);

            assertFalse(violations.isEmpty());
            assertTrue(violations.stream()
                    .anyMatch(v -> v.getMessage().equals("Expiration date is required")));
        }

        @Test
        @DisplayName("Should fail validation when expiration date is today")
        void shouldFailWhenExpirationDateIsToday() {
            CouponRequest request = new CouponRequest(
                    "ABC123",
                    "Valid description",
                    BigDecimal.valueOf(10.00),
                    LocalDate.now()
            );

            Set<ConstraintViolation<CouponRequest>> violations = validator.validate(request);

            assertFalse(violations.isEmpty());
            assertTrue(violations.stream()
                    .anyMatch(v -> v.getMessage().equals("Expiration date must be in the future")));
        }

        @Test
        @DisplayName("Should fail validation when expiration date is in the past")
        void shouldFailWhenExpirationDateIsInThePast() {
            CouponRequest request = new CouponRequest(
                    "ABC123",
                    "Valid description",
                    BigDecimal.valueOf(10.00),
                    LocalDate.now().minusDays(1)
            );

            Set<ConstraintViolation<CouponRequest>> violations = validator.validate(request);

            assertFalse(violations.isEmpty());
            assertTrue(violations.stream()
                    .anyMatch(v -> v.getMessage().equals("Expiration date must be in the future")));
        }
    }

    @Nested
    @DisplayName("Multiple violations tests")
    class MultipleViolationsTests {

        @Test
        @DisplayName("Should return multiple violations when multiple fields are invalid")
        void shouldReturnMultipleViolations() {
            CouponRequest request = new CouponRequest(
                    null,
                    null,
                    null,
                    null
            );

            Set<ConstraintViolation<CouponRequest>> violations = validator.validate(request);

            assertEquals(4, violations.size());
        }
    }
}
