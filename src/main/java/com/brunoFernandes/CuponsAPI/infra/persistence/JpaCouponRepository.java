package com.brunoFernandes.CuponsAPI.infra.persistence;

import com.brunoFernandes.CuponsAPI.domain.model.Coupon;
import com.brunoFernandes.CuponsAPI.domain.model.CouponRepository;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
public interface JpaCouponRepository extends JpaRepository<Coupon, UUID>, CouponRepository {
}
