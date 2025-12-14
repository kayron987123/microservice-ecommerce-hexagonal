\connect product_db;

CREATE TABLE categories
(
    id          UUID PRIMARY KEY,
    name        VARCHAR(100) UNIQUE NOT NULL,
    description TEXT,
    parent_id   UUID,
    created_at  TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at  TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    deleted_at  TIMESTAMP NULL,
    FOREIGN KEY (parent_id) REFERENCES categories (id) ON DELETE SET NULL
);
CREATE INDEX idx_parent_id ON categories(parent_id);

CREATE TABLE products
(
    id          UUID PRIMARY KEY,
    name        VARCHAR(255)        NOT NULL,
    description TEXT,
    price       DECIMAL(10, 2)      NOT NULL,
    sku         VARCHAR(100) UNIQUE NOT NULL,
    category_id UUID,
    status      VARCHAR(20) DEFAULT 'ACTIVE',
    created_at  TIMESTAMP   DEFAULT CURRENT_TIMESTAMP,
    updated_at  TIMESTAMP   DEFAULT CURRENT_TIMESTAMP,
    deleted_at  TIMESTAMP NULL,
    FOREIGN KEY (category_id) REFERENCES categories (id) ON DELETE SET NULL,
    CHECK (price >= 0)
);
CREATE INDEX idx_sku ON products(sku);
CREATE INDEX idx_category_id ON products(category_id);

CREATE TABLE product_images
(
    id            UUID PRIMARY KEY,
    product_id    UUID  NOT NULL,
    image_url     VARCHAR(500) NOT NULL,
    is_primary    BOOLEAN   DEFAULT FALSE,
    display_order INT       DEFAULT 0,
    created_at    TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (product_id) REFERENCES products (id) ON DELETE CASCADE
);
CREATE INDEX idx_product_id_images ON product_images(product_id);

CREATE TABLE product_reviews
(
    id         UUID PRIMARY KEY,
    product_id UUID NOT NULL,
    user_id    UUID NOT NULL,
    rating     INT         NOT NULL,
    comment    TEXT,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (product_id) REFERENCES products (id) ON DELETE CASCADE,
    CHECK (rating >= 1 AND rating <= 5)
);
CREATE INDEX idx_product_id_reviews ON product_reviews(product_id);