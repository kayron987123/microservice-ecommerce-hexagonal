\connect inventory_db;

CREATE TABLE inventories
(
    id                UUID PRIMARY KEY,
    sku               VARCHAR(100) UNIQUE NOT NULL,
    quantity          INT       DEFAULT 0,
    reserved_quantity INT       DEFAULT 0,
    version           BIGINT    DEFAULT 0,
    created_at        TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    last_updated      TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    CHECK (quantity >= 0),
    CHECK (reserved_quantity >= 0)
);
CREATE INDEX idx_sku ON inventories(sku);