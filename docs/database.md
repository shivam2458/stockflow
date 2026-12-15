# StockFlow Database Architecture

## Overview

StockFlow uses PostgreSQL 17 as its relational database,
Flyway for version-controlled schema migrations, and
Spring Data JPA with Hibernate for Java persistence.

## Database Tables

| Table | Purpose |
|---|---|
| users | User accounts and roles |
| stores | Physical store locations |
| user_stores | User-to-store assignments |
| categories | Product categories |
| products | Product catalog and pricing |
| inventory | Product quantities at each store |
| transfers | Inter-store stock transfers |
| transfer_items | Products included in transfers |
| sales | Store sales transactions |
| sale_items | Products included in sales |
| stock_movements | Inventory movement history |

Flyway also maintains its own schema history table.

## Entity Relationships

- Users and stores have a many-to-many relationship.
- Categories have a one-to-many relationship with products.
- Stores and products are connected through inventory.
- Transfers reference source and destination stores.
- Transfers contain multiple transfer items.
- Sales belong to stores and contain multiple sale items.
- Stock movements reference inventory records and users.

## Data Integrity

- Primary and foreign key constraints.
- Unique product SKUs.
- Unique inventory records per store and product.
- Non-negative inventory quantities and prices.
- Positive sale and transfer quantities.
- Decimal monetary values using BigDecimal in Java.
- Optimistic locking on inventory using JPA @Version.

## Persistence Layer

The backend contains ten JPA entities and eight Spring
Data JPA repositories.

Sale items and transfer items are managed through their
parent entities.

Repository queries support product lookup, user lookup,
store inventory, low-stock detection, and transaction
history.

## Database Migrations

Initial schema:

backend/src/main/resources/db/migration/V1__initial_schema.sql

Applied migrations must not be modified. Future schema
changes will use new versioned migration files.

## Development Data

Synthetic demo data is maintained separately from
production schema migrations.

Script: scripts/seed_demo_data.sql

Current demo dataset:

- 3 stores
- 4 categories
- 12 products
- 36 inventory records
- 3 low-stock inventory records

## Testing

Database constraint tests:

scripts/test_database.sql

Java persistence tests:

backend/src/test/java/com/stockflow/PersistenceTests.java

Day 2 verification:

- 5 database constraint tests passed.
- 7 automated Java tests passed.
- Zero failures and errors.
- PostgreSQL container healthy.
- Application health endpoint returned HTTP 200.

## Future Implementation

Business services will implement transactional inventory
updates, authorization, stock transfers, sales processing,
and concurrency handling.

Additional isolated integration tests will be introduced
as business functionality is implemented.
