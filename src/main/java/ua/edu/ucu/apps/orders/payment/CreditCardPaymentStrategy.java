package ua.edu.ucu.apps.orders.payment;

/** A card payment strategy that validates the number with the Luhn check. */
public class CreditCardPaymentStrategy implements Payment {
    private final boolean validCard;
    private double charged;

    public CreditCardPaymentStrategy(String cardNumber) {
        validCard = isValidCard(cardNumber);
    }

    @Override
    public boolean pay(double amount) {
        if (!validCard || !Double.isFinite(amount) || amount <= 0) {
            return false;
        }
        charged += amount;
        return true;
    }

    public double getCharged() {
        return charged;
    }

    private static boolean isValidCard(String cardNumber) {
        if (cardNumber == null) {
            return false;
        }
        String digits = cardNumber.replace(" ", "");
        if (!digits.matches("[0-9]{16}")) {
            return false;
        }

        int sum = 0;
        boolean doubleDigit = false;
        for (int i = digits.length() - 1; i >= 0; i--) {
            int digit = digits.charAt(i) - '0';
            if (doubleDigit) {
                digit *= 2;
                if (digit > 9) {
                    digit -= 9;
                }
            }
            sum += digit;
            doubleDigit = !doubleDigit;
        }
        return sum % 10 == 0;
    }
}
