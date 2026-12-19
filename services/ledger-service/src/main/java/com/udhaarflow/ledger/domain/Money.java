package com.udhaarflow.ledger.domain;
import java.util.Objects;
/** Money in paise. Never float/double for money. Immutable value object. */
public record Money(long paise) {
  public Money { if (paise < 0) throw new IllegalArgumentException("Money cannot be negative"); }
  public static Money ofRupees(long rupees) { return new Money(Math.multiplyExact(rupees, 100)); }
  public Money plus(Money other) { return new Money(Math.addExact(paise, Objects.requireNonNull(other).paise)); }
  public Money minus(Money other) {
    long result = Math.subtractExact(paise, Objects.requireNonNull(other).paise);
    if (result < 0) throw new IllegalArgumentException("Balance cannot go negative");
    return new Money(result);
  }
  public boolean isZero() { return paise == 0; }
}
