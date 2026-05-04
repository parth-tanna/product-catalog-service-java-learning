CREATE TABLE reviews (
    id         BIGINT AUTO_INCREMENT PRIMARY KEY,
    comment    VARCHAR(500),
    product_id BIGINT,
    CONSTRAINT fk_review_product FOREIGN KEY (product_id) REFERENCES products (id)
);
