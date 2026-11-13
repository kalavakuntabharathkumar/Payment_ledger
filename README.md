# Payment Ledger and Settlement Reconciliation Service

Java 17 / Spring Boot REST service demonstrating double-entry transfers, idempotency, and O(n) settlement matching.

## Run locally
Requires Docker and Java 17+ (or use Docker Compose).
```bash
docker compose up --build
```
API listens on `http://localhost:8080`.

## Create a transfer
```bash
curl -i http://localhost:8080/api/v1/transfers \
  -H 'Content-Type: application/json' -H 'Idempotency-Key: transfer-0001' \
  -d '{"debitAccount":"merchant-1","creditAccount":"clearing","amount":25.00}'
```
Create initial accounts before use by inserting rows in `accounts` (or add a provisioning endpoint for a real deployment). A repeated key returns the original transaction result. The unique database constraint is the final race-condition guard; production deployments should additionally lock account rows and compare request fingerprints so key reuse with a different payload is rejected.

## Tests and coverage
```bash
mvn clean verify
```
JaCoCo report: `target/site/jacoco/index.html`.

## Configuration
`DB_URL`, `DB_USER`, `DB_PASSWORD`, and `PORT` are environment variables. CI runs Maven verification on pushes and pull requests. EC2 deployment requires repository secrets `EC2_HOST`, `EC2_USER`, and `EC2_SSH_KEY`; complete the deploy script with your registry and host-specific rollout policy.

## Design notes
- MVC controller -> service -> Spring Data repositories.
- `ledger_transactions.idempotency_key` has a unique constraint.
- Reconciliation builds a reference-to-queue hash index and scans ledger rows once.
- Amounts use `BigDecimal`; no floating-point money arithmetic.
