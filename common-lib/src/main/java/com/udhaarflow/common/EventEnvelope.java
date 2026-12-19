package com.udhaarflow.common;
import java.time.Instant; import java.util.UUID;
/** Kafka event wrapper: id for idempotent consumers, tenant for partitioning. */
public record EventEnvelope<T>(UUID eventId, String eventType, UUID tenantId, Instant occurredAt, T payload) {
  public static <T> EventEnvelope<T> of(String type, UUID tenantId, T payload) {
    return new EventEnvelope<>(UUID.randomUUID(), type, tenantId, Instant.now(), payload);
  }
}
