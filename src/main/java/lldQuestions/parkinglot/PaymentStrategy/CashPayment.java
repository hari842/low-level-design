package lldQuestions.parkinglot.PaymentStrategy;

public class CashPayment implements  IPaymentStrategy {
    public CashPayment(double fee) {
    }

    @Override
    public void processPayment(double amount) {
        System.out.println("Processing cash payment of $" + amount);
        System.out.println("Cash payment completed successfully.");
    }
}
