# payment-service

Razorpay/UPI links, idempotent webhook processing

Owns its own DB schema. Communicates via REST (sync queries) + Kafka events (async). No cross-service DB access.
