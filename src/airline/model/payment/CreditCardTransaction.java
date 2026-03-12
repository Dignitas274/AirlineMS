package airline.model.payment;

import airline.enums.PaymentStatus;

/**
 * Processes payments via credit card.
 *
 * POLYMORPHISM: Extends Payment and provides a concrete implementation
 * of makeTransaction() for credit card processing logic.
 */
public class CreditCardTransaction extends Payment {

    private String nameOnCard;
    private String cardNumber;    // last 4 digits stored for display
    private String expiryDate;

    public CreditCardTransaction(int paymentId, double amount,
                                 String nameOnCard, String cardNumber,
                                 String expiryDate) {
        super(paymentId, amount);
        this.nameOnCard = nameOnCard;
        this.cardNumber = cardNumber;
        this.expiryDate = expiryDate;
    }

    /**
     * POLYMORPHISM: Overrides Payment.makeTransaction().
     * Simulates credit card authorization.
     */
    @Override
    public boolean makeTransaction() {
        System.out.println("[CreditCard] Charging $"
                + String.format("%.2f", getAmount())
                + " to card ending in " + getLast4());
        // Simulate successful authorization
        setStatus(PaymentStatus.COMPLETED);
        System.out.println("[CreditCard] Transaction APPROVED.");
        return true;
    }

    @Override
    public String getPaymentType() { return "CreditCardTransaction"; }

    private String getLast4() {
        return cardNumber.length() >= 4
                ? cardNumber.substring(cardNumber.length() - 4)
                : cardNumber;
    }

    public String getNameOnCard() { return nameOnCard; }
    public String getCardNumber() { return cardNumber; }
}
