package com.brunoFernandes.CuponsAPI.infra.persistence;

import com.brunoFernandes.CuponsAPI.domain.model.Coupon;
import com.brunoFernandes.CuponsAPI.domain.model.CouponCode;
import com.brunoFernandes.CuponsAPI.domain.model.CouponStatus;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.boot.test.autoconfigure.orm.jpa.TestEntityManager;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;

@DataJpaTest
@DisplayName("JpaCouponRepository Integration Tests")
class JpaCouponRepositoryTest {

    @Autowired
    private JpaCouponRepository repository;

    @Autowired
    private TestEntityManager entityManager;

    private Coupon validCoupon;

    @BeforeEach
    void setUp() {
        validCoupon = new Coupon(
                new CouponCode("ABC123"),
                "Test coupon description",
                BigDecimal.valueOf(10.00),
                LocalDate.now().plusDays(30),
                LocalDate.now(),
                CouponStatus.ACTIVE
        );
        validCoupon.setPublished(false);
    }

    @Nested
    @DisplayName("Save operation tests")
    class SaveTests {

        @Test
        @DisplayName("Should save coupon and generate UUID")
        void shouldSaveCouponAndGenerateUuid() {
            Coupon savedCoupon = repository.save(validCoupon);

            assertNotNull(savedCoupon.getId());
            assertEquals("ABC123", savedCoupon.getCode().getValue());
            assertEquals("Test coupon description", savedCoupon.getDescription());
        }

        @Test
        @DisplayName("Should persist coupon to database")
        void shouldPersistCouponToDatabase() {
            Coupon savedCoupon = repository.save(validCoupon);
            entityManager.flush();
            entityManager.clear();

            Optional<Coupon> foundCoupon = repository.findById(savedCoupon.getId());

            assertTrue(foundCoupon.isPresent());
            assertEquals(savedCoupon.getId(), foundCoupon.get().getId());
        }

        @Test
        @DisplayName("Should save coupon with all fields")
        void shouldSaveCouponWithAllFields() {
            validCoupon.setPublished(true);

            Coupon savedCoupon = repository.save(validCoupon);
            entityManager.flush();
            entityManager.clear();

            Optional<Coupon> foundCoupon = repository.findById(savedCoupon.getId());

            assertTrue(foundCoupon.isPresent());
            Coupon coupon = foundCoupon.get();
            assertEquals("ABC123", coupon.getCode().getValue());
            assertEquals("Test coupon description", coupon.getDescription());
            assertEquals(0, BigDecimal.valueOf(10.00).compareTo(coupon.getDiscountValue()));
            assertEquals(CouponStatus.ACTIVE, coupon.getStatus());
            assertTrue(coupon.getPublished());
        }

        @Test
        @DisplayName("Should update existing coupon")
        void shouldUpdateExistingCoupon() {
            Coupon savedCoupon = repository.save(validCoupon);
            entityManager.flush();

            savedCoupon.setDescription("Updated description");
            savedCoupon.setDiscountValue(BigDecimal.valueOf(20.00));
            repository.save(savedCoupon);
            entityManager.flush();
            entityManager.clear();

            Optional<Coupon> foundCoupon = repository.findById(savedCoupon.getId());

            assertTrue(foundCoupon.isPresent());
            assertEquals("Updated description", foundCoupon.get().getDescription());
            assertEquals(0, BigDecimal.valueOf(20.00).compareTo(foundCoupon.get().getDiscountValue()));
        }
    }

    @Nested
    @DisplayName("FindById operation tests")
    class FindByIdTests {

        @Test
        @DisplayName("Should find coupon by id")
        void shouldFindCouponById() {
            Coupon savedCoupon = repository.save(validCoupon);
            entityManager.flush();
            entityManager.clear();

            Optional<Coupon> foundCoupon = repository.findById(savedCoupon.getId());

            assertTrue(foundCoupon.isPresent());
            assertEquals(savedCoupon.getId(), foundCoupon.get().getId());
        }

        @Test
        @DisplayName("Should return empty optional when coupon not found")
        void shouldReturnEmptyOptionalWhenNotFound() {
            UUID nonExistentId = UUID.randomUUID();

            Optional<Coupon> foundCoupon = repository.findById(nonExistentId);

            assertTrue(foundCoupon.isEmpty());
        }
    }

    @Nested
    @DisplayName("FindAll operation tests")
    class FindAllTests {

        @Test
        @DisplayName("Should find all coupons")
        void shouldFindAllCoupons() {
            Coupon coupon1 = new Coupon(
                    new CouponCode("CODE01"),
                    "Coupon 1",
                    BigDecimal.valueOf(5.00),
                    LocalDate.now().plusDays(10),
                    LocalDate.now(),
                    CouponStatus.ACTIVE
            );
            coupon1.setPublished(false);

            Coupon coupon2 = new Coupon(
                    new CouponCode("CODE02"),
                    "Coupon 2",
                    BigDecimal.valueOf(15.00),
                    LocalDate.now().plusDays(20),
                    LocalDate.now(),
                    CouponStatus.ACTIVE
            );
            coupon2.setPublished(true);

            repository.save(coupon1);
            repository.save(coupon2);
            entityManager.flush();
            entityManager.clear();

            List<Coupon> coupons = repository.findAll();

            assertEquals(2, coupons.size());
        }

        @Test
        @DisplayName("Should return empty list when no coupons exist")
        void shouldReturnEmptyListWhenNoCouponsExist() {
            List<Coupon> coupons = repository.findAll();

            assertTrue(coupons.isEmpty());
        }
    }

    @Nested
    @DisplayName("Delete operation tests")
    class DeleteTests {

        @Test
        @DisplayName("Should delete coupon")
        void shouldDeleteCoupon() {
            Coupon savedCoupon = repository.save(validCoupon);
            entityManager.flush();
            UUID couponId = savedCoupon.getId();

            repository.delete(savedCoupon);
            entityManager.flush();
            entityManager.clear();

            Optional<Coupon> foundCoupon = repository.findById(couponId);

            assertTrue(foundCoupon.isEmpty());
        }

        @Test
        @DisplayName("Should delete coupon by id")
        void shouldDeleteCouponById() {
            Coupon savedCoupon = repository.save(validCoupon);
            entityManager.flush();
            UUID couponId = savedCoupon.getId();

            repository.deleteById(couponId);
            entityManager.flush();
            entityManager.clear();

            Optional<Coupon> foundCoupon = repository.findById(couponId);

            assertTrue(foundCoupon.isEmpty());
        }
    }

    @Nested
    @DisplayName("Count operation tests")
    class CountTests {

        @Test
        @DisplayName("Should return correct count")
        void shouldReturnCorrectCount() {
            repository.save(validCoupon);

            Coupon anotherCoupon = new Coupon(
                    new CouponCode("XYZ789"),
                    "Another coupon",
                    BigDecimal.valueOf(25.00),
                    LocalDate.now().plusDays(60),
                    LocalDate.now(),
                    CouponStatus.ACTIVE
            );
            anotherCoupon.setPublished(false);
            repository.save(anotherCoupon);

            entityManager.flush();

            long count = repository.count();

            assertEquals(2, count);
        }

        @Test
        @DisplayName("Should return zero when no coupons exist")
        void shouldReturnZeroWhenNoCouponsExist() {
            long count = repository.count();

            assertEquals(0, count);
        }
    }

    @Nested
    @DisplayName("ExistsById operation tests")
    class ExistsByIdTests {

        @Test
        @DisplayName("Should return true when coupon exists")
        void shouldReturnTrueWhenCouponExists() {
            Coupon savedCoupon = repository.save(validCoupon);
            entityManager.flush();

            boolean exists = repository.existsById(savedCoupon.getId());

            assertTrue(exists);
        }

        @Test
        @DisplayName("Should return false when coupon does not exist")
        void shouldReturnFalseWhenCouponDoesNotExist() {
            UUID nonExistentId = UUID.randomUUID();

            boolean exists = repository.existsById(nonExistentId);

            assertFalse(exists);
        }
    }

}
