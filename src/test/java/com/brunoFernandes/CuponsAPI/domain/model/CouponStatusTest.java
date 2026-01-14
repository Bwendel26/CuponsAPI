package com.brunoFernandes.CuponsAPI.domain.model;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("CouponStatus Enum Tests")
class CouponStatusTest {

    @Test
    @DisplayName("Should have ACTIVE status")
    void shouldHaveActiveStatus() {
        CouponStatus status = CouponStatus.ACTIVE;
        assertEquals("ACTIVE", status.name());
    }

    @Test
    @DisplayName("Should have DELETED status")
    void shouldHaveDeletedStatus() {
        CouponStatus status = CouponStatus.DELETED;
        assertEquals("DELETED", status.name());
    }

    @Test
    @DisplayName("Should have exactly 2 values")
    void shouldHaveExactlyTwoValues() {
        assertEquals(2, CouponStatus.values().length);
    }

    @Test
    @DisplayName("Should parse ACTIVE from string")
    void shouldParseActiveFromString() {
        CouponStatus status = CouponStatus.valueOf("ACTIVE");
        assertEquals(CouponStatus.ACTIVE, status);
    }

    @Test
    @DisplayName("Should parse DELETED from string")
    void shouldParseDeletedFromString() {
        CouponStatus status = CouponStatus.valueOf("DELETED");
        assertEquals(CouponStatus.DELETED, status);
    }

    @Test
    @DisplayName("Should throw IllegalArgumentException for invalid status")
    void shouldThrowExceptionForInvalidStatus() {
        assertThrows(IllegalArgumentException.class,
                () -> CouponStatus.valueOf("INVALID"));
    }
}
