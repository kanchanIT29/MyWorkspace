INSERT INTO customers (id, name, email) VALUES ('c1', 'Alice Smith', 'alice@example.com');
INSERT INTO customers (id, name, email) VALUES ('c2', 'Bob Jones', 'bob@example.com');

INSERT INTO orders (order_number, customer_id, status, total_amount, created_at, updated_at) VALUES
('ORD-1001', 'c1', 'COMPLETED', 120.50, CURRENT_TIMESTAMP(), CURRENT_TIMESTAMP()),
('ORD-1002', 'c2', 'PENDING', 45.00, CURRENT_TIMESTAMP(), CURRENT_TIMESTAMP());
