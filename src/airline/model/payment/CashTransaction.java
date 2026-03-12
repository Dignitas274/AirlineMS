package airline.model.payment;

import airline.enums.PaymentStatus;

/**
 * Processes cash payments made at the counter.
 *
 * POLYMORPHISM: Extends Payment and provides cash-specific
 * transaction processing logic, including change calculation.
 */
public class CashTransaction extends Payment {

    private double cashTendered;  // amount physically handed over

    public CashTransaction(int paymentId, double amount, double cashTendered) {
        super(paymentId, amount);
        this.cashTendered = cashTendered;
    }

    /**
     * POLYMORPHISM: Overrides Payment.makeTransaction().
     * Validates sufficient cash was tendered and computes change.
     */
    @Override
    public boolean makeTransaction() {
        System.out.println("[Cash] Amount due:     $" + String.format("%.2f", getAmount()));
        System.out.println("[Cash] Cash tendered:  $" + String.format("%.2f", cashTendered));

        if (cashTendered < getAmount()) {
            System.out.println("[Cash] Insufficient cash. Transaction DECLINED.");
            setStatus(PaymentStatus.DECLINED);
            return false;
        }

        double change = cashTendered - getAmount();
        System.out.println("[Cash] Change returned: $" + String.format("%.2f", change));
        setStatus(PaymentStatus.COMPLETED);
        System.out.println("[Cash] Cash payment COMPLETE.");
        return true;
    }

    @Override
    public String getPaymentType() { return "CashTransaction"; }

    public double getCashTendered() { return cashTendered; }
}
