package com.brunoFernandes.CuponsAPI.application.service;

import com.brunoFernandes.CuponsAPI.application.dto.CouponRequest;
import com.brunoFernandes.CuponsAPI.application.dto.CouponResponse;
import com.brunoFernandes.CuponsAPI.domain.model.Coupon;
import com.brunoFernandes.CuponsAPI.domain.model.CouponCode;
import com.brunoFernandes.CuponsAPI.domain.model.CouponStatus;
import com.brunoFernandes.CuponsAPI.infra.persistence.JpaCouponRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.data.crossstore.ChangeSetPersister;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Optional;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
@DisplayName("CouponService Tests")
class CouponServiceTest {

    @Mock
    private JpaCouponRepository couponRepository;

    @InjectMocks
    private CouponService couponService;

    private CouponRequest validRequest;
    private Coupon savedCoupon;
    private UUID couponId;

    @BeforeEach
    void setUp() {
        couponId = UUID.randomUUID();
        validRequest = new CouponRequest(
                "ABC123",
                "Test coupon",
                BigDecimal.valueOf(10.00),
                LocalDate.now().plusDays(30)
        );

        savedCoupon = new Coupon(
                new CouponCode("ABC123"),
                "Test coupon",
                BigDecimal.valueOf(10.00),
                LocalDate.now().plusDays(30),
                LocalDate.now(),
                CouponStatus.ACTIVE
        );
        savedCoupon.setId(couponId);
        savedCoupon.setPublished(false);
    }

    @Nested
    @DisplayName("createCoupon method tests")
    class CreateCouponTests {

        @Test
        @DisplayName("Should create coupon successfully")
        void shouldCreateCouponSuccessfully() {
            when(couponRepository.save(any(Coupon.class))).thenReturn(savedCoupon);

            CouponResponse response = couponService.createCoupon(validRequest);

            assertNotNull(response);
            assertEquals(couponId, response.id());
            assertEquals("ABC123", response.code());
            assertEquals("Test coupon", response.description());
            assertEquals(BigDecimal.valueOf(10.00), response.discountValue());
            assertEquals(CouponStatus.ACTIVE, response.status());
            verify(couponRepository, times(1)).save(any(Coupon.class));
        }

        @Test
        @DisplayName("Should create coupon with correct values from request")
        void shouldCreateCouponWithCorrectValues() {
            ArgumentCaptor<Coupon> couponCaptor = ArgumentCaptor.forClass(Coupon.class);
            when(couponRepository.save(couponCaptor.capture())).thenReturn(savedCoupon);

            couponService.createCoupon(validRequest);

            Coupon capturedCoupon = couponCaptor.getValue();
            assertEquals("ABC123", capturedCoupon.getCode().getValue());
            assertEquals("Test coupon", capturedCoupon.getDescription());
            assertEquals(BigDecimal.valueOf(10.00), capturedCoupon.getDiscountValue());
            assertEquals(validRequest.expirationDate(), capturedCoupon.getExpirationDate());
            assertEquals(CouponStatus.ACTIVE, capturedCoupon.getStatus());
        }

        @Test
        @DisplayName("Should set status to ACTIVE when creating coupon")
        void shouldSetStatusToActiveWhenCreating() {
            ArgumentCaptor<Coupon> couponCaptor = ArgumentCaptor.forClass(Coupon.class);
            when(couponRepository.save(couponCaptor.capture())).thenReturn(savedCoupon);

            couponService.createCoupon(validRequest);

            assertEquals(CouponStatus.ACTIVE, couponCaptor.getValue().getStatus());
        }

        @Test
        @DisplayName("Should normalize coupon code when creating")
        void shouldNormalizeCouponCodeWhenCreating() {
            CouponRequest requestWithSpecialChars = new CouponRequest(
                    "AB-C1-23",
                    "Test coupon",
                    BigDecimal.valueOf(10.00),
                    LocalDate.now().plusDays(30)
            );
            ArgumentCaptor<Coupon> couponCaptor = ArgumentCaptor.forClass(Coupon.class);
            when(couponRepository.save(couponCaptor.capture())).thenReturn(savedCoupon);

            couponService.createCoupon(requestWithSpecialChars);

            assertEquals("ABC123", couponCaptor.getValue().getCode().getValue());
        }

        @Test
        @DisplayName("Should throw exception for invalid coupon code")
        void shouldThrowExceptionForInvalidCouponCode() {
            CouponRequest invalidRequest = new CouponRequest(
                    "AB",
                    "Test coupon",
                    BigDecimal.valueOf(10.00),
                    LocalDate.now().plusDays(30)
            );

            assertThrows(IllegalArgumentException.class,
                    () -> couponService.createCoupon(invalidRequest));

            verify(couponRepository, never()).save(any(Coupon.class));
        }

        @Test
        @DisplayName("Should throw exception for invalid description")
        void shouldThrowExceptionForInvalidDescription() {
            CouponRequest invalidRequest = new CouponRequest(
                    "ABC123",
                    "",
                    BigDecimal.valueOf(10.00),
                    LocalDate.now().plusDays(30)
            );

            assertThrows(IllegalArgumentException.class,
                    () -> couponService.createCoupon(invalidRequest));

            verify(couponRepository, never()).save(any(Coupon.class));
        }

        @Test
        @DisplayName("Should throw exception for invalid discount value")
        void shouldThrowExceptionForInvalidDiscountValue() {
            CouponRequest invalidRequest = new CouponRequest(
                    "ABC123",
                    "Test coupon",
                    BigDecimal.valueOf(0.1),
                    LocalDate.now().plusDays(30)
            );

            assertThrows(IllegalArgumentException.class,
                    () -> couponService.createCoupon(invalidRequest));

            verify(couponRepository, never()).save(any(Coupon.class));
        }

        @Test
        @DisplayName("Should throw exception for past expiration date")
        void shouldThrowExceptionForPastExpirationDate() {
            CouponRequest invalidRequest = new CouponRequest(
                    "ABC123",
                    "Test coupon",
                    BigDecimal.valueOf(10.00),
                    LocalDate.now().minusDays(1)
            );

            assertThrows(IllegalArgumentException.class,
                    () -> couponService.createCoupon(invalidRequest));

            verify(couponRepository, never()).save(any(Coupon.class));
        }
    }

    @Nested
    @DisplayName("delete method tests")
    class DeleteCouponTests {

        @Test
        @DisplayName("Should delete coupon successfully")
        void shouldDeleteCouponSuccessfully() throws ChangeSetPersister.NotFoundException {
            Coupon activeCoupon = new Coupon(
                    new CouponCode("ABC123"),
                    "Test coupon",
                    BigDecimal.valueOf(10.00),
                    LocalDate.now().plusDays(30),
                    LocalDate.now(),
                    CouponStatus.ACTIVE
            );
            activeCoupon.setId(couponId);

            when(couponRepository.findById(couponId)).thenReturn(Optional.of(activeCoupon));
            when(couponRepository.save(any(Coupon.class))).thenReturn(activeCoupon);

            couponService.delete(couponId);

            ArgumentCaptor<Coupon> couponCaptor = ArgumentCaptor.forClass(Coupon.class);
            verify(couponRepository).save(couponCaptor.capture());
            assertEquals(CouponStatus.DELETED, couponCaptor.getValue().getStatus());
        }

        @Test
        @DisplayName("Should throw NotFoundException when coupon not found")
        void shouldThrowNotFoundExceptionWhenCouponNotFound() {
            UUID nonExistentId = UUID.randomUUID();
            when(couponRepository.findById(nonExistentId)).thenReturn(Optional.empty());

            assertThrows(ChangeSetPersister.NotFoundException.class,
                    () -> couponService.delete(nonExistentId));

            verify(couponRepository, never()).save(any(Coupon.class));
        }

        @Test
        @DisplayName("Should throw exception when trying to delete already deleted coupon")
        void shouldThrowExceptionWhenDeletingAlreadyDeletedCoupon() {
            Coupon deletedCoupon = new Coupon(
                    new CouponCode("ABC123"),
                    "Test coupon",
                    BigDecimal.valueOf(10.00),
                    LocalDate.now().plusDays(30),
                    LocalDate.now(),
                    CouponStatus.DELETED
            );
            deletedCoupon.setId(couponId);

            when(couponRepository.findById(couponId)).thenReturn(Optional.of(deletedCoupon));

            assertThrows(IllegalArgumentException.class,
                    () -> couponService.delete(couponId));

            verify(couponRepository, never()).save(any(Coupon.class));
        }

        @Test
        @DisplayName("Should call findById with correct UUID")
        void shouldCallFindByIdWithCorrectUuid() throws ChangeSetPersister.NotFoundException {
            Coupon activeCoupon = new Coupon(
                    new CouponCode("ABC123"),
                    "Test coupon",
                    BigDecimal.valueOf(10.00),
                    LocalDate.now().plusDays(30),
                    LocalDate.now(),
                    CouponStatus.ACTIVE
            );
            activeCoupon.setId(couponId);

            when(couponRepository.findById(couponId)).thenReturn(Optional.of(activeCoupon));
            when(couponRepository.save(any(Coupon.class))).thenReturn(activeCoupon);

            couponService.delete(couponId);

            verify(couponRepository).findById(couponId);
        }
    }
}
