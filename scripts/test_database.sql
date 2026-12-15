\set ON_ERROR_STOP on

BEGIN;

DO $$
DECLARE
    test_category BIGINT;
    test_product BIGINT;
    test_store BIGINT;
BEGIN
    INSERT INTO categories (name)
    VALUES ('Constraint Test Category')
    RETURNING id INTO test_category;

    INSERT INTO stores (name, location)
    VALUES ('Constraint Test Store', 'Test Location')
    RETURNING id INTO test_store;

    INSERT INTO products (category_id, sku, name, price)
    VALUES (test_category, 'TEST-001', 'Test Product', 10.00)
    RETURNING id INTO test_product;

    -- Test 1: Negative inventory
    BEGIN
        INSERT INTO inventory (store_id, product_id, quantity)
        VALUES (test_store, test_product, -5);

        RAISE EXCEPTION 'FAIL: Negative inventory accepted';
    EXCEPTION
        WHEN check_violation THEN
            RAISE NOTICE 'PASS: Negative inventory rejected';
    END;

    -- Test 2: Duplicate SKU
    BEGIN
        INSERT INTO products (category_id, sku, name, price)
        VALUES (test_category, 'TEST-001', 'Duplicate', 20.00);

        RAISE EXCEPTION 'FAIL: Duplicate SKU accepted';
    EXCEPTION
        WHEN unique_violation THEN
            RAISE NOTICE 'PASS: Duplicate SKU rejected';
    END;

    -- Test 3: Negative product price
    BEGIN
        INSERT INTO products (category_id, sku, name, price)
        VALUES (test_category, 'TEST-002', 'Invalid Price', -10.00);

        RAISE EXCEPTION 'FAIL: Negative price accepted';
    EXCEPTION
        WHEN check_violation THEN
            RAISE NOTICE 'PASS: Negative price rejected';
    END;

    -- Test 4: Duplicate inventory record
    INSERT INTO inventory (store_id, product_id, quantity)
    VALUES (test_store, test_product, 50);

    BEGIN
        INSERT INTO inventory (store_id, product_id, quantity)
        VALUES (test_store, test_product, 25);

        RAISE EXCEPTION 'FAIL: Duplicate inventory accepted';
    EXCEPTION
        WHEN unique_violation THEN
            RAISE NOTICE 'PASS: Duplicate inventory rejected';
    END;

    -- Test 5: Invalid foreign key
    BEGIN
        INSERT INTO inventory (store_id, product_id, quantity)
        VALUES (-1, test_product, 10);

        RAISE EXCEPTION 'FAIL: Invalid store accepted';
    EXCEPTION
        WHEN foreign_key_violation THEN
            RAISE NOTICE 'PASS: Invalid foreign key rejected';
    END;

    RAISE NOTICE 'ALL 5 DATABASE CONSTRAINT TESTS PASSED';
END $$;

ROLLBACK;
