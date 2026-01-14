package com.brunoFernandes.CuponsAPI.domain.model;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("Coupon Entity Tests")
class CouponTest {

    private CouponCode validCode;
    private String validDescription;
    private BigDecimal validDiscountValue;
    private LocalDate validExpirationDate;
    private LocalDate validCreatedAt;

    @BeforeEach
    void setUp() {
        validCode = new CouponCode("ABC123");
        validDescription = "Test coupon description";
        validDiscountValue = BigDecimal.valueOf(10.00);
        validExpirationDate = LocalDate.now().plusDays(30);
        validCreatedAt = LocalDate.now();
    }

    @Nested
    @DisplayName("Constructor validation tests")
    class ConstructorTests {

        @Test
        @DisplayName("Should create valid Coupon with all valid parameters")
        void shouldCreateValidCoupon() {
            Coupon coupon = new Coupon(
                    validCode,
                    validDescription,
                    validDiscountValue,
                    validExpirationDate,
                    validCreatedAt,
                    CouponStatus.ACTIVE
            );

            assertNotNull(coupon);
            assertEquals(validCode, coupon.getCode());
            assertEquals(validDescription, coupon.getDescription());
            assertEquals(validDiscountValue, coupon.getDiscountValue());
            assertEquals(validExpirationDate, coupon.getExpirationDate());
            assertEquals(CouponStatus.ACTIVE, coupon.getStatus());
        }

        @Test
        @DisplayName("Should create coupon with minimum discount value of 0.5")
        void shouldCreateCouponWithMinimumDiscount() {
            Coupon coupon = new Coupon(
                    validCode,
                    validDescription,
                    BigDecimal.valueOf(0.5),
                    validExpirationDate,
                    validCreatedAt,
                    CouponStatus.ACTIVE
            );

            assertNotNull(coupon);
            assertEquals(BigDecimal.valueOf(0.5), coupon.getDiscountValue());
        }

        @Test
        @DisplayName("Should create coupon with expiration date equals today")
        void shouldCreateCouponWithExpirationDateToday() {
            Coupon coupon = new Coupon(
                    validCode,
                    validDescription,
                    validDiscountValue,
                    LocalDate.now(),
                    validCreatedAt,
                    CouponStatus.ACTIVE
            );

            assertNotNull(coupon);
            assertEquals(LocalDate.now(), coupon.getExpirationDate());
        }
    }

    @Nested
    @DisplayName("Description validation tests")
    class DescriptionValidationTests {

        @Test
        @DisplayName("Should throw IllegalArgumentException when description is null")
        void shouldThrowExceptionWhenDescriptionIsNull() {
            IllegalArgumentException exception = assertThrows(IllegalArgumentException.class,
                    () -> new Coupon(
                            validCode,
                            null,
                            validDiscountValue,
                            validExpirationDate,
                            validCreatedAt,
                            CouponStatus.ACTIVE
                    ));

            assertEquals("Description cannot be Null or Empty", exception.getMessage());
        }

        @Test
        @DisplayName("Should throw IllegalArgumentException when description is empty")
        void shouldThrowExceptionWhenDescriptionIsEmpty() {
            IllegalArgumentException exception = assertThrows(IllegalArgumentException.class,
                    () -> new Coupon(
                            validCode,
                            "",
                            validDiscountValue,
                            validExpirationDate,
                            validCreatedAt,
                            CouponStatus.ACTIVE
                    ));

            assertEquals("Description cannot be Null or Empty", exception.getMessage());
        }

        @Test
        @DisplayName("Should throw IllegalArgumentException when description is blank")
        void shouldThrowExceptionWhenDescriptionIsBlank() {
            IllegalArgumentException exception = assertThrows(IllegalArgumentException.class,
                    () -> new Coupon(
                            validCode,
                            "   ",
                            validDiscountValue,
                            validExpirationDate,
                            validCreatedAt,
                            CouponStatus.ACTIVE
                    ));

            assertEquals("Description cannot be Null or Empty", exception.getMessage());
        }
    }

    @Nested
    @DisplayName("Discount value validation tests")
    class DiscountValueValidationTests {

        @Test
        @DisplayName("Should throw IllegalArgumentException when discount value is null")
        void shouldThrowExceptionWhenDiscountValueIsNull() {
            IllegalArgumentException exception = assertThrows(IllegalArgumentException.class,
                    () -> new Coupon(
                            validCode,
                            validDescription,
                            null,
                            validExpirationDate,
                            validCreatedAt,
                            CouponStatus.ACTIVE
                    ));

            assertEquals("discountValue cannot be null", exception.getMessage());
        }

        @Test
        @DisplayName("Should throw IllegalArgumentException when discount value is less than 0.5")
        void shouldThrowExceptionWhenDiscountValueIsLessThanMinimum() {
            IllegalArgumentException exception = assertThrows(IllegalArgumentException.class,
                    () -> new Coupon(
                            validCode,
                            validDescription,
                            BigDecimal.valueOf(0.4),
                            validExpirationDate,
                            validCreatedAt,
                            CouponStatus.ACTIVE
                    ));

            assertEquals("discountValue cannot be less than 0.5", exception.getMessage());
        }

        @Test
        @DisplayName("Should throw IllegalArgumentException when discount value is zero")
        void shouldThrowExceptionWhenDiscountValueIsZero() {
            IllegalArgumentException exception = assertThrows(IllegalArgumentException.class,
                    () -> new Coupon(
                            validCode,
                            validDescription,
                            BigDecimal.ZERO,
                            validExpirationDate,
                            validCreatedAt,
                            CouponStatus.ACTIVE
                    ));

            assertEquals("discountValue cannot be less than 0.5", exception.getMessage());
        }

        @Test
        @DisplayName("Should throw IllegalArgumentException when discount value is negative")
        void shouldThrowExceptionWhenDiscountValueIsNegative() {
            IllegalArgumentException exception = assertThrows(IllegalArgumentException.class,
                    () -> new Coupon(
                            validCode,
                            validDescription,
                            BigDecimal.valueOf(-1.0),
                            validExpirationDate,
                            validCreatedAt,
                            CouponStatus.ACTIVE
                    ));

            assertEquals("discountValue cannot be less than 0.5", exception.getMessage());
        }
    }

    @Nested
    @DisplayName("Expiration date validation tests")
    class ExpirationDateValidationTests {

        @Test
        @DisplayName("Should throw NullPointerException when expiration date is null")
        void shouldThrowExceptionWhenExpirationDateIsNull() {
            NullPointerException exception = assertThrows(NullPointerException.class,
                    () -> new Coupon(
                            validCode,
                            validDescription,
                            validDiscountValue,
                            null,
                            validCreatedAt,
                            CouponStatus.ACTIVE
                    ));

            assertEquals("expirationDate is null", exception.getMessage());
        }

        @Test
        @DisplayName("Should throw IllegalArgumentException when expiration date is in the past")
        void shouldThrowExceptionWhenExpirationDateIsInThePast() {
            IllegalArgumentException exception = assertThrows(IllegalArgumentException.class,
                    () -> new Coupon(
                            validCode,
                            validDescription,
                            validDiscountValue,
                            LocalDate.now().minusDays(1),
                            validCreatedAt,
                            CouponStatus.ACTIVE
                    ));

            assertEquals("expirationDate is before createdAt", exception.getMessage());
        }
    }

    @Nested
    @DisplayName("Delete method tests")
    class DeleteMethodTests {

        @Test
        @DisplayName("Should delete coupon successfully")
        void shouldDeleteCouponSuccessfully() {
            Coupon coupon = new Coupon(
                    validCode,
                    validDescription,
                    validDiscountValue,
                    validExpirationDate,
                    validCreatedAt,
                    CouponStatus.ACTIVE
            );

            coupon.delete();

            assertEquals(CouponStatus.DELETED, coupon.getStatus());
            assertTrue(coupon.isDeleted());
        }

        @Test
        @DisplayName("Should throw IllegalArgumentException when trying to delete already deleted coupon")
        void shouldThrowExceptionWhenDeletingAlreadyDeletedCoupon() {
            Coupon coupon = new Coupon(
                    validCode,
                    validDescription,
                    validDiscountValue,
                    validExpirationDate,
                    validCreatedAt,
                    CouponStatus.DELETED
            );

            IllegalArgumentException exception = assertThrows(IllegalArgumentException.class,
                    coupon::delete);

            assertEquals("Coupon already has been deleted", exception.getMessage());
        }
    }

    @Nested
    @DisplayName("IsDeleted method tests")
    class IsDeletedMethodTests {

        @Test
        @DisplayName("Should return true when coupon status is DELETED")
        void shouldReturnTrueWhenStatusIsDeleted() {
            Coupon coupon = new Coupon(
                    validCode,
                    validDescription,
                    validDiscountValue,
                    validExpirationDate,
                    validCreatedAt,
                    CouponStatus.DELETED
            );

            assertTrue(coupon.isDeleted());
        }

        @Test
        @DisplayName("Should return false when coupon status is ACTIVE")
        void shouldReturnFalseWhenStatusIsActive() {
            Coupon coupon = new Coupon(
                    validCode,
                    validDescription,
                    validDiscountValue,
                    validExpirationDate,
                    validCreatedAt,
                    CouponStatus.ACTIVE
            );

            assertFalse(coupon.isDeleted());
        }
    }

    @Nested
    @DisplayName("Publish method tests")
    class PublishMethodTests {

        @Test
        @DisplayName("Should publish coupon successfully")
        void shouldPublishCouponSuccessfully() {
            Coupon coupon = new Coupon(
                    validCode,
                    validDescription,
                    validDiscountValue,
                    validExpirationDate,
                    validCreatedAt,
                    CouponStatus.ACTIVE
            );
            coupon.setPublished(false);

            coupon.publish();

            assertTrue(coupon.getPublished());
        }
    }

    @Nested
    @DisplayName("NoArgsConstructor tests")
    class NoArgsConstructorTests {

        @Test
        @DisplayName("Should create empty coupon with no-args constructor")
        void shouldCreateEmptyCoupon() {
            Coupon coupon = new Coupon();

            assertNotNull(coupon);
            assertNull(coupon.getId());
            assertNull(coupon.getCode());
            assertNull(coupon.getDescription());
        }
    }

    @Nested
    @DisplayName("Setter tests")
    class SetterTests {

        @Test
        @DisplayName("Should set all fields using setters")
        void shouldSetAllFieldsUsingSetters() {
            Coupon coupon = new Coupon();

            coupon.setCode(validCode);
            coupon.setDescription(validDescription);
            coupon.setDiscountValue(validDiscountValue);
            coupon.setExpirationDate(validExpirationDate);
            coupon.setStatus(CouponStatus.ACTIVE);
            coupon.setPublished(true);

            assertEquals(validCode, coupon.getCode());
            assertEquals(validDescription, coupon.getDescription());
            assertEquals(validDiscountValue, coupon.getDiscountValue());
            assertEquals(validExpirationDate, coupon.getExpirationDate());
            assertEquals(CouponStatus.ACTIVE, coupon.getStatus());
            assertTrue(coupon.getPublished());
        }
    }
}
