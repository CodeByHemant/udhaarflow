package com.udhaarflow.common;
import java.time.Instant;
/** RFC 7807 problem details. One error shape across all services. */
public record ApiError(String type, String title, int status, String detail, String correlationId, Instant timestamp) {
  public static ApiError of(int status, String title, String detail, String correlationId) {
    return new ApiError("about:blank", title, status, detail, correlationId, Instant.now());
  }
}
