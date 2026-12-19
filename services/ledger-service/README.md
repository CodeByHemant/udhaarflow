# ledger-service

Invoices, partial payments, balance/overdue rules (money in paise)

Owns its own DB schema. Communicates via REST (sync queries) + Kafka events (async). No cross-service DB access.
