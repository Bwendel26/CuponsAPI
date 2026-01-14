package com.brunoFernandes.CuponsAPI.domain.model;

import java.util.Optional;
import java.util.UUID;

public interface CouponRepository {

    <S extends Coupon> S save(S coupon);
    void delete(Coupon coupon);
    Optional<Coupon> findById(UUID id);
}
