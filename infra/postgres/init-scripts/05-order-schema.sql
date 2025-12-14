\connect order_db;

CREATE TABLE orders
(
    id                   UUID PRIMARY KEY,
    order_number         VARCHAR(50) UNIQUE NOT NULL,
    user_id              UUID        NOT NULL,
    total_amount         DECIMAL(10, 2)     NOT NULL,
    status               VARCHAR(30) DEFAULT 'PENDING',
    payment_method       VARCHAR(50),
    shipping_street      VARCHAR(255)       NOT NULL,
    shipping_city        VARCHAR(100)       NOT NULL,
    shipping_state       VARCHAR(100)       NOT NULL,
    shipping_postal_code VARCHAR(20)        NOT NULL,
    shipping_country     VARCHAR(100)       NOT NULL,
    created_at           TIMESTAMP   DEFAULT CURRENT_TIMESTAMP,
    updated_at           TIMESTAMP   DEFAULT CURRENT_TIMESTAMP,
    deleted_at           TIMESTAMP NULL
);
CREATE INDEX idx_order_number ON orders(order_number);
CREATE INDEX idx_user_id ON orders(user_id);
CREATE INDEX idx_status ON orders(status);

CREATE TABLE order_items
(
    id           UUID PRIMARY KEY,
    order_id     UUID    NOT NULL,
    product_id   UUID    NOT NULL,
    product_sku  VARCHAR(100)   NOT NULL,
    product_name VARCHAR(255)   NOT NULL,
    quantity     INT            NOT NULL,
    unit_price   DECIMAL(10, 2) NOT NULL,
    subtotal     DECIMAL(10, 2) NOT NULL,
    created_at   TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (order_id) REFERENCES orders (id) ON DELETE CASCADE
);
CREATE INDEX idx_order_id ON order_items(order_id);

CREATE TABLE order_status_history
(
    id         UUID PRIMARY KEY,
    order_id   UUID NOT NULL,
    old_status VARCHAR(30),
    new_status VARCHAR(30) NOT NULL,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (order_id) REFERENCES orders (id) ON DELETE CASCADE
);
