package com.udhaarflow.common;
import java.util.UUID;
/** Tenant of current request. Set by gateway/auth filter, cleared after request. */
public final class TenantContext {
  private static final ThreadLocal<UUID> TENANT = new ThreadLocal<>();
  private TenantContext() {}
  public static void set(UUID tenantId) { TENANT.set(tenantId); }
  public static UUID require() {
    UUID id = TENANT.get();
    if (id == null) throw new IllegalStateException("Tenant context missing");
    return id;
  }
  public static void clear() { TENANT.remove(); }
}
