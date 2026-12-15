\set ON_ERROR_STOP on

BEGIN;

-- Stores
INSERT INTO stores (name, location)
SELECT v.name, v.location
FROM (
    VALUES
        ('Downtown Store', 'Cleveland, OH'),
        ('Westside Store', 'Lakewood, OH'),
        ('Northside Store', 'Medina, OH')
) AS v(name, location)
WHERE NOT EXISTS (
    SELECT 1 FROM stores s WHERE s.name = v.name
);

-- Categories
INSERT INTO categories (name)
VALUES
    ('Computers'),
    ('Accessories'),
    ('Networking'),
    ('Storage')
ON CONFLICT (name) DO NOTHING;

-- Products
INSERT INTO products (category_id, sku, name, price)
SELECT c.id, v.sku, v.name, v.price
FROM (
    VALUES
        ('Computers', 'CMP-001', 'Business Laptop', 899.99),
        ('Computers', 'CMP-002', 'Desktop Computer', 749.99),
        ('Computers', 'CMP-003', 'Computer Monitor', 249.99),
        ('Accessories', 'ACC-001', 'Wireless Mouse', 29.99),
        ('Accessories', 'ACC-002', 'Mechanical Keyboard', 89.99),
        ('Accessories', 'ACC-003', 'USB-C Hub', 49.99),
        ('Networking', 'NET-001', 'Wi-Fi Router', 119.99),
        ('Networking', 'NET-002', 'Ethernet Switch', 59.99),
        ('Networking', 'NET-003', 'Ethernet Cable', 12.99),
        ('Storage', 'STG-001', '1TB SSD', 99.99),
        ('Storage', 'STG-002', '2TB External HDD', 79.99),
        ('Storage', 'STG-003', '128GB USB Drive', 19.99)
) AS v(category, sku, name, price)
JOIN categories c ON c.name = v.category
ON CONFLICT (sku) DO NOTHING;

-- Inventory for each product at each demo store
INSERT INTO inventory (
    store_id,
    product_id,
    quantity,
    low_stock_threshold
)
SELECT
    s.id,
    p.id,
    CASE
        WHEN p.sku = 'CMP-001'
            AND s.name = 'Downtown Store' THEN 5
        WHEN p.sku = 'ACC-001'
            AND s.name = 'Westside Store' THEN 3
        WHEN p.sku = 'STG-001'
            AND s.name = 'Northside Store' THEN 0
        WHEN s.name = 'Downtown Store' THEN 50
        WHEN s.name = 'Westside Store' THEN 35
        ELSE 25
    END,
    10
FROM stores s
CROSS JOIN products p
WHERE s.name IN (
    'Downtown Store',
    'Westside Store',
    'Northside Store'
)
AND p.sku IN (
    'CMP-001', 'CMP-002', 'CMP-003',
    'ACC-001', 'ACC-002', 'ACC-003',
    'NET-001', 'NET-002', 'NET-003',
    'STG-001', 'STG-002', 'STG-003'
)
ON CONFLICT (store_id, product_id) DO NOTHING;

COMMIT;
