# UdhaarFlow Roadmap

## Phase 1 — Collections MVP (Days 1-30, daily commits)
- Days 1-3: repo, README, Docker Compose (Postgres/Redis/Kafka), Flyway, health endpoint, CI
- Days 4-7: auth JWT+RBAC, tenants, customers CRUD + tests
- Days 8-12: invoices, partial payments, balance/overdue logic, ledger unit tests
- Days 13-17: reminder scheduler → Kafka → consumer (log sender), owner approval, Redis rate-limit
- Days 18-21: WhatsApp Cloud API test number, templates, delivery webhook
- Days 22-25: Razorpay test payment links, idempotent webhook, replay test
- Days 26-28: dashboard APIs, simple React/TS UI
- Days 29-30: seed demo, deploy, build-in-public post

## Phase 2 — Online Ordering (Days 31-60)
- Product catalog (SKU, price, MOQ)
- Retailer order link + WhatsApp order flow
- Order → invoice auto-create with credit terms
- Credit-limit / overdue check at order time
- Order lifecycle + dispatch/delivery status on WhatsApp
- Repeat-order pre-fill

## Phase 3 — Scale
- GST invoice PDF, Tally/Vyapar import
- Hindi/regional templates, voice-note reminders
- Collection analytics, defaulter risk score
- Split reminder/payment into services if load demands

## Validation (parallel, Week 1)
Talk to 10 wholesalers. Go signal: 3+ pilot interest, 1+ paid pilot.
