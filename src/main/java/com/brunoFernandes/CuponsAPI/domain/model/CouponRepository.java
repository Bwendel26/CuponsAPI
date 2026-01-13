package com.brunoFernandes.CuponsAPI.domain.model;

public interface CouponRepository {

    Coupon save(Coupon coupon);
    void delete(Coupon coupon);
}
