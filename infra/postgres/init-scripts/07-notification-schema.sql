\connect notification_db;

CREATE TABLE notifications
(
    id              UUID PRIMARY KEY,
    user_id         UUID NOT NULL,
    type            VARCHAR(50) NOT NULL,
    subject         VARCHAR(255),
    message         TEXT        NOT NULL,
    status          VARCHAR(30) DEFAULT 'PENDING',
    recipient_email VARCHAR(255),
    sent_at         TIMESTAMP NULL,
    error_message   TEXT,
    retry_count     INT         DEFAULT 0,
    created_at      TIMESTAMP   DEFAULT CURRENT_TIMESTAMP,
    updated_at      TIMESTAMP   DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE notification_templates
(
    id               UUID PRIMARY KEY,
    name             VARCHAR(100) UNIQUE NOT NULL,
    type             VARCHAR(50)         NOT NULL,
    subject          VARCHAR(255),
    template_content TEXT                NOT NULL,
    created_at       TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at       TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);