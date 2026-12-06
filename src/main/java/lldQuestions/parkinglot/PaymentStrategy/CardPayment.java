package lldQuestions.parkinglot.PaymentStrategy;

public class CardPayment implements IPaymentStrategy {

    public CardPayment(double fee) {
    }

    @Override
    public void processPayment(double amount) {
        System.out.println("Processing card payment of $" + amount);
        System.out.println("Card payment completed successfully.");
    }
}
