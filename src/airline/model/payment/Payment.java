package airline.model.payment;

import airline.enums.PaymentStatus;

/**
 * Abstract base class for all payment methods.
 *
 * POLYMORPHISM: Payment is abstract and cannot be instantiated.
 * Concrete subclasses — CreditCardTransaction, CheckTransaction,
 * CashTransaction — each implement makeTransaction() differently.
 *
 * This demonstrates the Strategy pattern combined with polymorphism:
 * Itinerary.makePayment(Payment) accepts ANY subtype, and the correct
 * makeTransaction() is invoked at runtime.
 */
public abstract class Payment {

    private int           paymentId;
    private double        amount;
    private PaymentStatus status;

    protected Payment(int paymentId, double amount) {
        this.paymentId = paymentId;
        this.amount    = amount;
        this.status    = PaymentStatus.PENDING;
    }

    /**
     * Template method — each subclass implements how the transaction is processed.
     * @return true if the transaction succeeded
     */
    public abstract boolean makeTransaction();

    /**
     * Returns a human-readable description of this payment type.
     * Overridden by each subclass (runtime polymorphism).
     */
    public abstract String getPaymentType();

    // ── Getters / Setters
    public int           getPaymentId() { return paymentId; }
    public double        getAmount()    { return amount; }
    public PaymentStatus getStatus()    { return status; }

    protected void setStatus(PaymentStatus status) { this.status = status; }

    @Override
    public String toString() {
        return getPaymentType() + "{id=" + paymentId
                + ", amount=$" + String.format("%.2f", amount)
                + ", status=" + status + "}";
    }
}
