package com.udhaarflow.common;
import java.util.UUID;
public final class CorrelationId {
  public static final String HEADER = "X-Correlation-Id";
  private static final ThreadLocal<String> CURRENT = new ThreadLocal<>();
  private CorrelationId() {}
  public static String getOrCreate(String incoming) {
    String id = (incoming == null || incoming.isBlank()) ? UUID.randomUUID().toString() : incoming;
    CURRENT.set(id); return id;
  }
  public static String current() { return CURRENT.get(); }
  public static void clear() { CURRENT.remove(); }
}
