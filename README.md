# UdhaarFlow

WhatsApp payment collection for Indian wholesalers & distributors who sell on udhaar (credit).
Traders stop awkwardly chasing payments: UdhaarFlow tracks dues, sends owner-approved WhatsApp
reminders with UPI payment links, and auto-marks invoices paid via idempotent payment webhooks.

## Why
- Credit sales are everyday practice in wholesale trade; chasing payment manually kills cash flow.
- Existing ledger apps record dues. UdhaarFlow closes the loop: reminder → UPI pay → auto-reconcile.

## Core features (MVP)
- Multi-tenant trader accounts, JWT auth, RBAC (owner / staff)
- Customers with credit limit + payment terms
- Invoices/dues, partial payments, balance & overdue auto-calculated (money in paise, never float)
- Reminder engine: due-2d, due date, +3d, +7d, +15d — owner approves before send
- WhatsApp reminders with UPI link/QR; Razorpay webhook marks paid (idempotent, replay-safe)
- Dashboard: outstanding, overdue, "who to call today", collection rate
- Audit log for every reminder / payment / status change

## Future: Online Ordering (Phase 2)
Retailers reorder from their wholesaler inside UdhaarFlow instead of phone calls:
- Product catalog per trader (SKU, price, MOQ, stock flag)
- Retailer order link / WhatsApp order flow (no app install)
- Order → auto-creates invoice with credit terms → enters reminder engine
- Credit-limit check at order time; block/warn if overdue beyond limit
- Order status: PLACED → CONFIRMED → DISPATCHED → DELIVERED → PAID
- Repeat-order: last order pre-filled, one-tap reorder

This turns UdhaarFlow from collections tool into the trader's full order-to-cash system.

## Architecture
Microservices, database-per-service, event-driven. Full detail: [docs/ARCHITECTURE.md](docs/ARCHITECTURE.md)
- `api-gateway` routing, JWT, Redis rate-limit
- `auth-service` tenants/users/RBAC · `customer-service` credit limits/terms
- `ledger-service` invoices/payments/balance · `reminder-service` scheduler + Kafka + owner approval
- `payment-service` UPI links + idempotent webhooks · `order-service` Phase 2 ordering
- `notification-service` WhatsApp/SMS/email with provider rate limits
- Kafka events + transactional outbox, idempotent consumers, saga for order-to-cash
- Hexagonal architecture + SOLID inside each service, Money value object (paise), Invoice state machine
- Load targets: 10k reminders/min burst, p95 API < 200ms, verified with k6

## Run locally
```bash
docker compose up -d   # Postgres, Redis, Kafka
./mvnw spring-boot:run
```

## Pricing
Starter ₹499/mo · Growth ₹999/mo · Pro ₹1,499/mo

## Status
Day 1 scaffold — see ROADMAP.md for 30-day daily-commit plan.
