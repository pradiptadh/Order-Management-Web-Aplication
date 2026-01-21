INSERT INTO orders (
    customer_name,
    item_name,
    amount,
    status,
    created_at,
    updated_at
) VALUES
      ('Pradipta', 'Laptop', 150000.00, 'CREATED', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
      ('Dwi', 'Smartphone', 250000.00, 'CREATED', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
      ('Haryadi', 'Tablet', 500000.00, 'CANCELLED', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);