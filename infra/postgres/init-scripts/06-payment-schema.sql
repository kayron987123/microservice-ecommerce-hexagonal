\connect payment_db;

CREATE TABLE payments
(
    id                UUID PRIMARY KEY,
    payment_reference VARCHAR(100) UNIQUE NOT NULL,
    order_id          UUID         NOT NULL,
    user_id           UUID         NOT NULL,
    amount            DECIMAL(10, 2)      NOT NULL,
    payment_method    VARCHAR(50)         NOT NULL,
    status            VARCHAR(30) DEFAULT 'PENDING',
    transaction_id    VARCHAR(255),
    payment_gateway   VARCHAR(50),
    created_at        TIMESTAMP   DEFAULT CURRENT_TIMESTAMP,
    updated_at        TIMESTAMP   DEFAULT CURRENT_TIMESTAMP,
    CONSTRAINT uq_order_payment_success UNIQUE (order_id, status)
);
CREATE INDEX idx_order_id ON payments(order_id);

CREATE TABLE payment_transactions
(
    id               VARCHAR(36) PRIMARY KEY,
    payment_id       UUID    NOT NULL,
    transaction_type VARCHAR(50)    NOT NULL,
    amount           DECIMAL(10, 2) NOT NULL,
    status           VARCHAR(30)    NOT NULL,
    response_code    VARCHAR(50),
    response_message TEXT,
    created_at       TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (payment_id) REFERENCES payments (id) ON DELETE CASCADE
);