# notification-service

WhatsApp/SMS/email sending, templates, delivery webhooks

Owns its own DB schema. Communicates via REST (sync queries) + Kafka events (async). No cross-service DB access.
