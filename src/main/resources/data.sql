-- CUSTOMER
INSERT INTO customer (name) VALUES ('Aishwarya');

INSERT INTO transactions (customer_id, amount, transaction_date)
VALUES (1, 20, CURRENT_DATE - 20);

INSERT INTO transactions (customer_id, amount, transaction_date)
VALUES (1, 70, CURRENT_DATE - 30);

INSERT INTO transactions (customer_id, amount, transaction_date)
VALUES (1, 90, CURRENT_DATE - 40);

INSERT INTO transactions (customer_id, amount, transaction_date)
VALUES (1, 170, CURRENT_DATE - 10);

-- ✅ High value → (180-100)*2 + 50 = 210 points
INSERT INTO transactions (customer_id, amount, transaction_date)
VALUES (1, 120, CURRENT_DATE - 25);

INSERT INTO transactions (customer_id, amount, transaction_date)
VALUES (1, 50, CURRENT_DATE - 60);

INSERT INTO transactions (customer_id, amount, transaction_date)
VALUES (1, 280, CURRENT_DATE - 90);

INSERT INTO transactions (customer_id, amount, transaction_date)
VALUES (1, 100, CURRENT_DATE - 70);

INSERT INTO transactions (customer_id, amount, transaction_date)
VALUES (1, 200, CURRENT_DATE - 150);

