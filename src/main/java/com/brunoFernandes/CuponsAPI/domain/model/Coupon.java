package com.brunoFernandes.CuponsAPI.domain.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.UUID;

@Getter
@Setter
@NoArgsConstructor
@Entity
@Table(name = "coupon")
public class Coupon {

    private static final BigDecimal MINIMUN_DISCOUNT_AMOUNT = BigDecimal.valueOf(0.5);

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Embedded
    @AttributeOverride(name = "value", column = @Column(name = "code", nullable = false, length = 6))
    private CouponCode code;

    @Column(name = "description", nullable = false)
    private String description;

    @Column(name = "discount_value", nullable = false,precision = 10, scale = 2)
    private BigDecimal discountValue;

    @Column(name = "expiration_date", nullable = false)
    private LocalDate expirationDate;

    @Enumerated(EnumType.STRING)
    @Column(name = "status", nullable = false, length = 10)
    private CouponStatus status;

    @Column(name = "published", nullable = false)
    private Boolean published;

    @CreationTimestamp
    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDate createdAt;

    public Coupon (CouponCode code, String description, BigDecimal discountValue, LocalDate expirationDate, LocalDate createdAt, CouponStatus status) {

        validateDescription(description);
        validateDiscountValue(discountValue);
        validateExpirationDate(expirationDate);

        this.code = code;
        this.description = description;
        this.discountValue = discountValue;
        this.expirationDate = expirationDate;
        this.status = status;
    }

    private void validateDescription (String description) {
        if (description == null || description.isBlank())
            throw new IllegalArgumentException("Description cannot be Null or Empty");
    }

    private void validateDiscountValue(BigDecimal discountValue) {
        if  (discountValue == null) {
            throw new IllegalArgumentException("discountValue cannot be null");
        }
        if  (discountValue.compareTo(MINIMUN_DISCOUNT_AMOUNT) < 0) {
            throw new IllegalArgumentException("discountValue cannot be less than 0.5");
        }
    }

    private void validateExpirationDate(LocalDate expirationDate) {
        if (expirationDate == null) {
            throw new NullPointerException("expirationDate is null");
        }

        if (expirationDate.isBefore(LocalDate.now())) {
            throw new IllegalArgumentException("expirationDate is before createdAt");
        }
    }

    public void delete() {
        if (isDeleted()) {
            throw new IllegalArgumentException("Coupon already has been deleted");
        }
        this.status = CouponStatus.DELETED;
    }

    public boolean isDeleted() {
        return CouponStatus.DELETED.equals(this.status);
    }

    public void publish() {
        this.published = true;
    }
}
