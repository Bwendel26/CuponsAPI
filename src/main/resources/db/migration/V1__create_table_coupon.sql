CREATE TABLE coupon (
    id UUID PRIMARY KEY,
    code VARCHAR(6) NOT NULL,
    description TEXT NOT NULL,
    discount_value DECIMAL(10, 2) NOT NULL,
    expiration_date DATE NOT NULL,
    status VARCHAR(10) NOT NULL,
    published BOOLEAN NOT NULL DEFAULT FALSE,
    created_at DATE NOT NULL DEFAULT CURRENT_DATE
);

CREATE INDEX idx_coupon_code ON coupon(code);
CREATE INDEX idx_coupon_status ON coupon(status);