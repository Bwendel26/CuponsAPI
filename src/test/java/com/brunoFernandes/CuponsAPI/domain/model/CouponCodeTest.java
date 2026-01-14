package com.brunoFernandes.CuponsAPI.domain.model;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("CouponCode Value Object Tests")
class CouponCodeTest {

    @Nested
    @DisplayName("Constructor validation tests")
    class ConstructorTests {

        @Test
        @DisplayName("Should create valid CouponCode with exactly 6 alphanumeric characters")
        void shouldCreateValidCouponCode() {
            CouponCode couponCode = new CouponCode("ABC123");

            assertNotNull(couponCode);
            assertEquals("ABC123", couponCode.getValue());
        }

        @Test
        @DisplayName("Should create valid CouponCode with lowercase characters")
        void shouldCreateValidCouponCodeWithLowercase() {
            CouponCode couponCode = new CouponCode("abc123");

            assertNotNull(couponCode);
            assertEquals("abc123", couponCode.getValue());
        }

        @Test
        @DisplayName("Should throw NullPointerException when value is null")
        void shouldThrowExceptionWhenValueIsNull() {
            NullPointerException exception = assertThrows(NullPointerException.class,
                    () -> new CouponCode(null));

            assertEquals("value is null", exception.getMessage());
        }

        @Test
        @DisplayName("Should throw NullPointerException when value is empty after normalization")
        void shouldThrowExceptionWhenValueIsEmpty() {
            NullPointerException exception = assertThrows(NullPointerException.class,
                    () -> new CouponCode(""));

            assertEquals("value is empty", exception.getMessage());
        }

        @Test
        @DisplayName("Should throw NullPointerException when value contains only special characters")
        void shouldThrowExceptionWhenValueContainsOnlySpecialCharacters() {
            NullPointerException exception = assertThrows(NullPointerException.class,
                    () -> new CouponCode("!@#$%^"));

            assertEquals("value is empty", exception.getMessage());
        }

        @Test
        @DisplayName("Should throw IllegalArgumentException when value length is less than 6")
        void shouldThrowExceptionWhenValueLengthIsLessThan6() {
            IllegalArgumentException exception = assertThrows(IllegalArgumentException.class,
                    () -> new CouponCode("ABC12"));

            assertEquals("value length is not equal to required length", exception.getMessage());
        }

        @Test
        @DisplayName("Should throw IllegalArgumentException when value length is greater than 6")
        void shouldThrowExceptionWhenValueLengthIsGreaterThan6() {
            IllegalArgumentException exception = assertThrows(IllegalArgumentException.class,
                    () -> new CouponCode("ABC1234"));

            assertEquals("value length is not equal to required length", exception.getMessage());
        }
    }

    @Nested
    @DisplayName("Normalization tests")
    class NormalizationTests {

        @Test
        @DisplayName("Should remove special characters and keep 6 alphanumeric")
        void shouldNormalizeRemovingSpecialCharacters() {
            CouponCode couponCode = new CouponCode("AB-C1-23");

            assertEquals("ABC123", couponCode.getValue());
        }

        @Test
        @DisplayName("Should remove spaces from value")
        void shouldRemoveSpacesFromValue() {
            CouponCode couponCode = new CouponCode("AB C1 23");

            assertEquals("ABC123", couponCode.getValue());
        }

        @Test
        @DisplayName("Should remove underscores from value")
        void shouldRemoveUnderscoresFromValue() {
            CouponCode couponCode = new CouponCode("AB_C1_23");

            assertEquals("ABC123", couponCode.getValue());
        }

        @Test
        @DisplayName("Should remove dots from value")
        void shouldRemoveDotsFromValue() {
            CouponCode couponCode = new CouponCode("AB.C1.23");

            assertEquals("ABC123", couponCode.getValue());
        }

        @Test
        @DisplayName("Should handle mixed special characters")
        void shouldHandleMixedSpecialCharacters() {
            CouponCode couponCode = new CouponCode("A!B@C#1$2%3");

            assertEquals("ABC123", couponCode.getValue());
        }

        @Test
        @DisplayName("Should fail when normalized value is too short")
        void shouldFailWhenNormalizedValueIsTooShort() {
            assertThrows(IllegalArgumentException.class,
                    () -> new CouponCode("A-B-C-1"));
        }
    }

    @Nested
    @DisplayName("Getter tests")
    class GetterTests {

        @Test
        @DisplayName("Should return correct value via getter")
        void shouldReturnCorrectValue() {
            CouponCode couponCode = new CouponCode("TEST12");

            assertEquals("TEST12", couponCode.getValue());
        }
    }
}
