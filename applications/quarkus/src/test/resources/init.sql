CREATE TABLE IF NOT EXISTS product
(
    id             INT PRIMARY KEY AUTO_INCREMENT,
    name           VARCHAR(255)   NOT NULL,
    description    TEXT,
    price          DECIMAL(10, 2) NOT NULL,
    currency       CHAR(3)   DEFAULT 'EUR',
    stock_quantity INT       DEFAULT 0,
    sku            VARCHAR(64),
    created_at     TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at     TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
);

INSERT INTO product (id, name, description, price, currency, stock_quantity, sku, created_at, updated_at)
VALUES (1,
        'Laptop Stand',
        'High-quality laptop stand with excellent reviews.',
        353.4,
        'GBP',
        464,
        'SKU000001',
        '2025-05-27 12:55:35',
        '2025-05-27 12:55:35');