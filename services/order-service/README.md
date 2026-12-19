# order-service

Phase 2 online ordering: catalog, orders, credit check, order->invoice

Owns its own DB schema. Communicates via REST (sync queries) + Kafka events (async). No cross-service DB access.
