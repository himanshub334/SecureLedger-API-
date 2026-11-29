# SecureLedger API

Java 21 / Spring Boot 3 REST API demonstrating secure account and transaction operations.

## Included
- JWT access tokens and opaque refresh-token rotation/revocation
- BCrypt password hashing and CUSTOMER/ADMIN roles
- Server-side account ownership checks
- MySQL schema managed by Flyway
- Transactional transfers with row locks and idempotency keys
- Bean Validation, consistent JSON errors, OpenAPI/Swagger
- JUnit 5, Testcontainers foundation, GitHub Actions and Dependency-Check
- OWASP ZAP baseline workflow

> Portfolio project only. It is not a production banking/payment system. The in-memory rate limiter is single-instance only; production deployments need distributed throttling, TLS, key management, monitoring, security review and regulatory controls.

## Run
1. Copy `.env.example` to `.env`; replace every example password and generate a base64 JWT secret with at least 32 random bytes.
2. Start MySQL: `docker compose up -d db`
3. Export the variables in `.env` into your shell, then run `mvn spring-boot:run`.
4. Swagger: http://localhost:8080/swagger-ui/index.html

## Main endpoints
- `POST /api/auth/register`, `/login`, `/refresh`, `/logout`
- `POST /api/accounts`, `GET /api/accounts`
- `GET /api/accounts/{id}/transactions`
- `POST /api/transfers` with `Idempotency-Key` header

Register body: `{"email":"alex@example.com","password":"StrongPass123!","fullName":"Alex Morgan"}`
Transfer body: `{"fromAccountId":1,"toAccountId":2,"amount":25.50,"currency":"INR","description":"Transfer"}`

## Checks
`mvn test`
`mvn -Pintegration verify` (requires Docker)
`mvn org.owasp:dependency-check-maven:check`

ZAP workflow is manually triggered in GitHub Actions. Baseline findings require human triage; a clean scan is not proof of security.

## GitHub
```bash
git init
git add .
git commit -m "Initial commit: SecureLedger API"
git branch -M main
git remote add origin https://github.com/himanshub334/secureledger-api.git
git push -u origin main
```
