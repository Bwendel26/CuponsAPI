package com.brunoFernandes.CuponsAPI.application.service;

import com.brunoFernandes.CuponsAPI.application.dto.CouponRequest;
import com.brunoFernandes.CuponsAPI.application.dto.CouponResponse;
import com.brunoFernandes.CuponsAPI.domain.model.Coupon;
import com.brunoFernandes.CuponsAPI.domain.model.CouponCode;
import com.brunoFernandes.CuponsAPI.domain.model.CouponStatus;
import com.brunoFernandes.CuponsAPI.infra.persistence.JpaCouponRepository;
import org.springframework.data.crossstore.ChangeSetPersister;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.UUID;

@Service
public class CouponService {

    JpaCouponRepository couponRepository;

    public CouponService(JpaCouponRepository couponRepository) {
        this.couponRepository = couponRepository;
    }

    @Transactional
    public CouponResponse createCoupon(CouponRequest request){
        Coupon coupon = new Coupon(
                new CouponCode(request.code()),
                request.description(),
                request.discountValue(),
                request.expirationDate(),
                LocalDate.now(),
                CouponStatus.ACTIVE
        );

        Coupon saved = couponRepository.save(coupon);
        return CouponResponse.from(saved);
    }

    @Transactional
    public void delete(UUID uuid) throws ChangeSetPersister.NotFoundException {
        Coupon coupon = couponRepository.findById(uuid).orElseThrow(
                () -> new ChangeSetPersister.NotFoundException());

        coupon.delete();
        couponRepository.save(coupon);
    }


}
