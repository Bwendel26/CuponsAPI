package com.brunoFernandes.CuponsAPI.domain.model;

import lombok.Getter;
import lombok.NoArgsConstructor;

@Getter
@NoArgsConstructor
public class CouponCode {

    private static final int REQUIRED_LENGTH = 6;
    private String value;

    public CouponCode (String value) {
        this.value = normalize(value);
        validate();
    }

    private String normalize(String value) {
        if(value == null) {
            throw new NullPointerException("value is null");
        }

        return value.replaceAll("[^a-zA-Z0-9]", "");
    }

    private void validate() {
        if (value.isEmpty()) {
            throw new NullPointerException("value is empty");
        }

        if  (value.length() != REQUIRED_LENGTH) {
            throw new IllegalArgumentException("value length is not equal to required length");
        }
    }
}
