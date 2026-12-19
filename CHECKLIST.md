# UdhaarFlow Build Checklist — Stage Wise

Rule: finish a stage fully (tests green, committed) before next. One stage = few days, daily commits.

## Stage 0 — Setup (Day 1-2)
- [ ] GitHub repo `udhaarflow` public, README, license, .gitignore
- [x] Monorepo structure: services/*, common-lib, docs/ (multi-module Maven, 2026-12-19)
- [x] Each service boots standalone: own pom, main class, port 8080-8087, /actuator/health
- [x] IDE-SETUP.md: IntelliJ first-run guide
- [x] Parent pom: Java 21, Spring Boot 3.4 (Spotless/Checkstyle still pending)
- [x] Docker Compose: Postgres, Redis, Kafka (Kafka UI still pending)
- [ ] GitHub Actions CI: build + test + lint (path-filtered per service)
- [ ] ADR-001: microservices + database-per-service decision

## Stage 1 — Common + Gateway (Day 3-4)
- [ ] common-lib: ApiError (RFC7807), CorrelationId filter, TenantContext, EventEnvelope
- [ ] api-gateway: routes to services, JWT validation filter
- [ ] Redis rate-limit at gateway (token bucket)
- [ ] Health endpoints + Actuator on all services

## Stage 2 — Auth Service (Day 5-7)
- [ ] Tenant signup, user registration, BCrypt passwords
- [ ] Login → JWT access + refresh token rotation
- [ ] RBAC: OWNER / STAFF roles, method security
- [ ] Flyway migrations, Testcontainers tests

## Stage 3 — Customer Service (Day 8-9)
- [ ] Customer CRUD (tenant-scoped, paginated, search)
- [ ] Credit limit + terms days validation
- [ ] Events: customer.created

## Stage 4 — Ledger Service ⭐ core (Day 10-14)
- [ ] Money value object + Invoice aggregate (done: domain skeleton)
- [ ] Create invoice, partial payment, balance, overdue job
- [ ] Transactional outbox → Kafka: invoice.created / invoice.overdue / payment.received
- [ ] Domain unit tests (state machine, overpayment, balance)
- [ ] Dashboard queries: outstanding, overdue, who-to-call

## Stage 5 — Reminder Service (Day 15-18)
- [ ] Schedule policy: due-2d, due, +3d, +7d, +15d (Factory pattern)
- [ ] Owner approval flow: PENDING → APPROVED → SENT
- [ ] Kafka consumer reminder.due, idempotent processing
- [ ] Redis rate-limit per tenant, DLQ + replay endpoint

## Stage 6 — Notification Service (Day 19-21)
- [ ] Channel Strategy: WhatsApp / SMS / Email
- [ ] WhatsApp Cloud API test number, Hindi+English templates
- [ ] Delivery status webhook, retry with backoff
- [ ] Provider token-bucket rate limiting

## Stage 7 — Payment Service (Day 22-25)
- [ ] Razorpay test mode: UPI payment link per invoice
- [ ] Webhook signature verification
- [ ] Idempotent webhook processing (event ID dedupe) + replay test
- [ ] payment.received event → ledger marks PAID

## Stage 8 — Frontend + Demo (Day 26-28)
- [ ] React/TS dashboard: login, customers, invoices, approvals, outstanding
- [ ] Seed demo data (1 trader, 20 customers, mixed dues)
- [ ] Demo GIF + screenshots in README

## Stage 9 — Deploy + Load Test (Day 29-30)
- [ ] Deploy: Railway/Render/Fly.io, env-based config, secrets
- [ ] k6 load test: reminder burst + webhook burst, publish results in README
- [ ] Build-in-public post (LinkedIn + Reddit r/developersIndia)
- [ ] Resume bullets updated with real numbers only

## Stage 10 — Online Ordering, Phase 2 (Day 31-45)
- [ ] order-service: product catalog CRUD (SKU, price, MOQ)
- [ ] Retailer order link (no login, signed token)
- [ ] Credit check saga: order.placed → customer credit → invoice created
- [ ] Order lifecycle: PLACED → CONFIRMED → DISPATCHED → DELIVERED → PAID
- [ ] WhatsApp order status updates, repeat-order pre-fill
- [ ] Overdue block: warn/block order if customer overdue > limit

## Stage 11 — Pilot + Earning (Day 46+)
- [ ] 10 trader validation conversations (script in plan)
- [ ] 1-3 paid pilots, feedback loop weekly
- [ ] Pricing page, Razorpay subscriptions ₹499/999/1499
- [ ] GST invoice PDF, Tally import

## Daily rule
1 small commit/day minimum. Tests green before commit. Conventional commits: feat(ledger): ...
