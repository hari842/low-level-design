
package lldQuestions.parkinglot.PaymentStrategy;




public class Payment{


    private final double amount;
    private final IPaymentStrategy paymentStrategy; // Payment strategy interface
    // Constructor to initialize the payment amount and payment strategy
    public Payment(double amount, IPaymentStrategy paymentStrategy) {
        this.amount = amount;
        this.paymentStrategy = paymentStrategy;
    }
    // Process the payment using the assigned strategy
    public void processPayment() {
        if (amount > 0) {
            paymentStrategy.processPayment(amount);  // Delegating to strategy
        } else {
            System.out.println("Invalid payment amount.");
        }
    }


}