package com.udhaarflow.ledger.domain;
import java.time.LocalDate;
import java.util.UUID;
/** Invoice aggregate. State transitions enforced here, not in controllers/services. */
public final class Invoice {
  private final UUID id; private final UUID tenantId; private final UUID customerId;
  private final Money amount; private Money paid; private final LocalDate dueDate;
  private InvoiceStatus status;
  public Invoice(UUID id, UUID tenantId, UUID customerId, Money amount, LocalDate dueDate) {
    this.id=id; this.tenantId=tenantId; this.customerId=customerId;
    this.amount=amount; this.paid=new Money(0); this.dueDate=dueDate; this.status=InvoiceStatus.OPEN;
  }
  public synchronized void recordPayment(Money payment) {
    if (status == InvoiceStatus.PAID) throw new IllegalStateException("Invoice already paid");
    if (payment.isZero()) throw new IllegalArgumentException("Payment must be positive");
    Money newPaid = paid.plus(payment);
    if (newPaid.paise() > amount.paise()) throw new IllegalArgumentException("Overpayment not allowed");
    this.paid = newPaid;
    this.status = newPaid.equals(amount) ? InvoiceStatus.PAID : InvoiceStatus.PARTIAL;
  }
  public void markOverdueIfDue(LocalDate today) {
    if (status != InvoiceStatus.PAID && today.isAfter(dueDate)) status = InvoiceStatus.OVERDUE;
  }
  public Money balance() { return amount.minus(paid); }
  public InvoiceStatus status() { return status; }
  public UUID id() { return id; } public UUID tenantId() { return tenantId; }
}
