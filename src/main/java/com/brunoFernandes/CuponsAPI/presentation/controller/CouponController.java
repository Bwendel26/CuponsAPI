package com.brunoFernandes.CuponsAPI.presentation.controller;

import com.brunoFernandes.CuponsAPI.domain.model.Coupon;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("api/v1/")
public class CouponController {

    @PostMapping
    public ResponseEntity<?> createCoupon(@RequestBody Coupon coupon) {
        return new ResponseEntity<>(coupon, HttpStatus.CREATED);
    }

    @PutMapping
    public ResponseEntity<?> updateCoupon(@RequestBody Coupon coupon) {
        return new ResponseEntity<>(coupon, HttpStatus.OK);
    }
}
