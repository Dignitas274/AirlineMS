package airline.model.payment;

import airline.enums.PaymentStatus;

/**
 * Processes payments via bank check.
 *
 * POLYMORPHISM: Extends Payment and provides check-specific
 * transaction processing logic.
 */
public class CheckTransaction extends Payment {

    private String bankName;
    private String checkNumber;

    public CheckTransaction(int paymentId, double amount,
                            String bankName, String checkNumber) {
        super(paymentId, amount);
        this.bankName    = bankName;
        this.checkNumber = checkNumber;
    }

    /**
     * POLYMORPHISM: Overrides Payment.makeTransaction().
     * Simulates check verification and processing (takes longer than card).
     */
    @Override
    public boolean makeTransaction() {
        System.out.println("[Check] Processing check #" + checkNumber
                + " from " + bankName
                + " for $" + String.format("%.2f", getAmount()));
        setStatus(PaymentStatus.SETTLING);
        System.out.println("[Check] Check submitted for clearing. Status: SETTLING.");
        setStatus(PaymentStatus.SETTLED);
        return true;
    }

    @Override
    public String getPaymentType() { return "CheckTransaction"; }

    public String getBankName()    { return bankName; }
    public String getCheckNumber() { return checkNumber; }
}
