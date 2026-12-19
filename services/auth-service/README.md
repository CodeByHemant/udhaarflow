# auth-service

Tenants, users, JWT issuance, RBAC (owner/staff)

Owns its own DB schema. Communicates via REST (sync queries) + Kafka events (async). No cross-service DB access.
