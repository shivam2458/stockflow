# StockFlow Security Architecture

## Overview

StockFlow uses Spring Security and JWT-based stateless
authentication to protect its REST APIs.

## Authentication

- Email and password authentication.
- BCrypt password hashing with a cost factor of 12.
- JWT access tokens with a one-hour expiration.
- Symmetric JWT signing using an environment-based secret.
- Bearer token authentication.
- Generic invalid credential responses.
- No server-side authentication sessions.

## Authorization

StockFlow supports three roles:

| Role | Admin API | Manager API | Store Access |
|------|-----------|-------------|--------------|
| ADMIN | Yes | Yes | All stores |
| MANAGER | No | Yes | Assigned stores |
| EMPLOYEE | No | No | Assigned stores |

Store assignments are maintained through the user_stores
database relationship.

## Authentication Flow

1. Client submits email and password.
2. Spring Security authenticates the credentials.
3. BCrypt verifies the stored password hash.
4. The application generates a signed JWT.
5. Client sends the JWT in the Authorization header.
6. Spring Security validates the token.
7. Role and store permissions determine access.

## API Endpoints

| Method | Endpoint | Access |
|--------|----------|--------|
| GET | /actuator/health | Public |
| POST | /api/auth/login | Public |
| GET | /api/auth/me | Authenticated |
| GET | /api/admin/check | Admin |
| GET | /api/manager/check | Admin, Manager |
| GET | /api/stores/{id}/access | Authorized store users |

## Environment Security

- JWT signing secrets are configured through environment variables.
- Local environment files are excluded from Git.
- Example environment files provide configuration templates.
- Demo accounts are intended for local development.
- Passwords are stored as BCrypt hashes.

## Testing

Verified results:

- 5 database constraint tests passed.
- 7 Java automated tests passed.
- 24 automated HTTP security checks passed.
- 15 manual authentication and authorization checks passed.

The automated HTTP security suite is located at:

scripts/test_security.py

## Current Limitations

- Refresh tokens are not implemented.
- Immediate JWT revocation is not implemented.
- Login rate limiting is not implemented.
- Production HTTPS configuration is pending.
- Token expiration requires additional testing.
- Future business endpoints require individual authorization tests.

