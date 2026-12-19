# reminder-service

Scheduler, Kafka reminder.due producer/consumer, owner approval, rate-limit

Owns its own DB schema. Communicates via REST (sync queries) + Kafka events (async). No cross-service DB access.
