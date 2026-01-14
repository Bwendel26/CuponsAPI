package com.brunoFernandes.CuponsAPI.application.dto;

import com.brunoFernandes.CuponsAPI.domain.model.Coupon;
import com.brunoFernandes.CuponsAPI.domain.model.CouponCode;
import com.brunoFernandes.CuponsAPI.domain.model.CouponStatus;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("CouponResponse DTO Tests")
class CouponResponseTest {

    private Coupon validCoupon;
    private UUID couponId;
    private LocalDate expirationDate;

    @BeforeEach
    void setUp() {
        couponId = UUID.randomUUID();
        expirationDate = LocalDate.now().plusDays(30);

        validCoupon = new Coupon(
                new CouponCode("ABC123"),
                "Test coupon description",
                BigDecimal.valueOf(15.50),
                expirationDate,
                LocalDate.now(),
                CouponStatus.ACTIVE
        );
        validCoupon.setId(couponId);
        validCoupon.setPublished(true);
    }

    @Nested
    @DisplayName("Factory method from() tests")
    class FromMethodTests {

        @Test
        @DisplayName("Should create CouponResponse from Coupon entity")
        void shouldCreateCouponResponseFromEntity() {
            CouponResponse response = CouponResponse.from(validCoupon);

            assertNotNull(response);
            assertEquals(couponId, response.id());
            assertEquals("ABC123", response.code());
            assertEquals("Test coupon description", response.description());
            assertEquals(BigDecimal.valueOf(15.50), response.discountValue());
            assertEquals(expirationDate, response.expirationDate());
            assertEquals(CouponStatus.ACTIVE, response.status());
            assertTrue(response.published());
        }

        @Test
        @DisplayName("Should map code value correctly from CouponCode")
        void shouldMapCodeValueCorrectly() {
            CouponResponse response = CouponResponse.from(validCoupon);

            assertEquals(validCoupon.getCode().getValue(), response.code());
        }

        @Test
        @DisplayName("Should map DELETED status correctly")
        void shouldMapDeletedStatusCorrectly() {
            Coupon deletedCoupon = new Coupon(
                    new CouponCode("DEL123"),
                    "Deleted coupon",
                    BigDecimal.valueOf(5.00),
                    LocalDate.now().plusDays(10),
                    LocalDate.now(),
                    CouponStatus.DELETED
            );
            deletedCoupon.setId(UUID.randomUUID());
            deletedCoupon.setPublished(false);

            CouponResponse response = CouponResponse.from(deletedCoupon);

            assertEquals(CouponStatus.DELETED, response.status());
            assertFalse(response.published());
        }

        @Test
        @DisplayName("Should map published false correctly")
        void shouldMapPublishedFalseCorrectly() {
            validCoupon.setPublished(false);

            CouponResponse response = CouponResponse.from(validCoupon);

            assertFalse(response.published());
        }

        @Test
        @DisplayName("Should handle null id in coupon")
        void shouldHandleNullIdInCoupon() {
            Coupon couponWithoutId = new Coupon(
                    new CouponCode("TEST12"),
                    "Test description",
                    BigDecimal.valueOf(10.00),
                    LocalDate.now().plusDays(30),
                    LocalDate.now(),
                    CouponStatus.ACTIVE
            );
            couponWithoutId.setPublished(false);

            CouponResponse response = CouponResponse.from(couponWithoutId);

            assertNull(response.id());
            assertEquals("TEST12", response.code());
        }
    }

    @Nested
    @DisplayName("Record constructor tests")
    class ConstructorTests {

        @Test
        @DisplayName("Should create CouponResponse with constructor")
        void shouldCreateCouponResponseWithConstructor() {
            CouponResponse response = new CouponResponse(
                    couponId,
                    "XYZ789",
                    "Custom description",
                    BigDecimal.valueOf(25.00),
                    expirationDate,
                    CouponStatus.ACTIVE,
                    true
            );

            assertEquals(couponId, response.id());
            assertEquals("XYZ789", response.code());
            assertEquals("Custom description", response.description());
            assertEquals(BigDecimal.valueOf(25.00), response.discountValue());
            assertEquals(expirationDate, response.expirationDate());
            assertEquals(CouponStatus.ACTIVE, response.status());
            assertTrue(response.published());
        }

        @Test
        @DisplayName("Should allow null values in constructor")
        void shouldAllowNullValuesInConstructor() {
            CouponResponse response = new CouponResponse(
                    null,
                    null,
                    null,
                    null,
                    null,
                    null,
                    null
            );

            assertNull(response.id());
            assertNull(response.code());
            assertNull(response.description());
            assertNull(response.discountValue());
            assertNull(response.expirationDate());
            assertNull(response.status());
            assertNull(response.published());
        }
    }

    @Nested
    @DisplayName("Record equality tests")
    class EqualityTests {

        @Test
        @DisplayName("Should be equal when all fields match")
        void shouldBeEqualWhenAllFieldsMatch() {
            CouponResponse response1 = new CouponResponse(
                    couponId,
                    "ABC123",
                    "Description",
                    BigDecimal.valueOf(10.00),
                    expirationDate,
                    CouponStatus.ACTIVE,
                    true
            );

            CouponResponse response2 = new CouponResponse(
                    couponId,
                    "ABC123",
                    "Description",
                    BigDecimal.valueOf(10.00),
                    expirationDate,
                    CouponStatus.ACTIVE,
                    true
            );

            assertEquals(response1, response2);
            assertEquals(response1.hashCode(), response2.hashCode());
        }

        @Test
        @DisplayName("Should not be equal when id differs")
        void shouldNotBeEqualWhenIdDiffers() {
            CouponResponse response1 = new CouponResponse(
                    UUID.randomUUID(),
                    "ABC123",
                    "Description",
                    BigDecimal.valueOf(10.00),
                    expirationDate,
                    CouponStatus.ACTIVE,
                    true
            );

            CouponResponse response2 = new CouponResponse(
                    UUID.randomUUID(),
                    "ABC123",
                    "Description",
                    BigDecimal.valueOf(10.00),
                    expirationDate,
                    CouponStatus.ACTIVE,
                    true
            );

            assertNotEquals(response1, response2);
        }
    }
}
