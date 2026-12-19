# UdhaarFlow Architecture — Microservices, Large Load, LLD

## Services (database-per-service, no shared DB)
| Service | Responsibility | Owns | Scale trigger |
|---|---|---|---|
| api-gateway | Routing, JWT validation, Redis rate-limit, correlation ID | — | Stateless, scale horizontally |
| auth-service | Tenants, users, JWT, RBAC | tenants, users | Login spikes |
| customer-service | Customers, credit limit, terms | customers | CRUD heavy |
| ledger-service | Invoices, payments, balance rules | invoices, payments | Money correctness, strong consistency |
| reminder-service | Scheduler, owner approval, Kafka produce/consume | reminders | Reminder bursts (month-end) |
| payment-service | UPI links, idempotent webhooks | payment_events | Webhook bursts |
| order-service | Catalog, orders, credit check (Phase 2) | products, orders | Order traffic |
| notification-service | WhatsApp/SMS/email, templates, delivery status | notifications | Provider rate limits |

Common library `common-lib`: error model, correlation ID filter, tenant context, event envelope. No business logic in common.

## Communication
- Sync REST only for queries needing immediate answer (e.g. order-service → customer-service credit check, with timeout + circuit breaker Resilience4j).
- Async Kafka for everything else: `invoice.created`, `invoice.overdue`, `reminder.due`, `payment.received`, `order.placed`, `notification.requested`.
- Transactional Outbox pattern in ledger/payment/order: DB write + outbox row in same tx, relay publishes to Kafka. No dual-write inconsistency.
- Idempotent consumers everywhere: store processed event IDs, dedupe. At-least-once delivery assumed.
- Saga (choreography) for order-to-cash: order.placed → credit check → invoice.created → reminder scheduled → payment.received → order PAID. Compensating events on failure.

## Large-load design
- Stateless services behind gateway; horizontal scaling, K8s HPA on CPU + Kafka consumer lag.
- Kafka partitioning by `tenant_id` (ordering per tenant, parallelism across tenants).
- Redis: rate-limit (token bucket, Lua atomic), idempotency keys, hot dashboard cache, distributed locks with TTL.
- PostgreSQL per service, indexes on (tenant_id, status, due_date), connection pooling PgBouncer, read replicas for dashboard.
- Backpressure: bounded queues, consumer concurrency caps, DLQ with replay tooling.
- WhatsApp provider limits respected via notification-service token bucket per tenant + global.
- Load test target: 10k reminders/min burst, 1k webhook/min, p95 API < 200ms (verify with k6, publish results).

## LLD principles enforced
- SOLID: single-responsibility classes, depend on interfaces (ports), constructor injection only.
- Hexagonal (ports & adapters) inside each service: `domain/` pure logic, `application/` use-cases, `adapter/in` REST/Kafka, `adapter/out` JPA/Kafka/HTTP.
- Domain rules in domain layer: Money value object (paise long), Invoice state machine OPEN→PARTIAL→PAID/OVERDUE, illegal transitions throw.
- Strategy pattern: reminder channel (WhatsApp/SMS/email), payment provider (Razorpay/UPI direct).
- Factory: reminder schedule policy; Observer via domain events; Builder for complex requests.
- No anemic entities where rules matter; DTOs at boundaries, never expose JPA entities.
- Fail fast validation, typed exceptions → RFC7807 problem details.
- Tests: domain unit tests, Testcontainers integration, contract tests for events, webhook replay test.

## Code quality gates
- Spotless/google-java-format, Checkstyle, Sonar, JaCoCo coverage gate on domain/application.
- Conventional commits, PR template, GitHub Actions: build + test + lint per service (path-filtered).
- ADRs in docs/adr/ for every major decision — interviewers read these.
