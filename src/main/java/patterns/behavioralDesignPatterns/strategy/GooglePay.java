package patterns.behavioralDesignPatterns.strategy;

public class GooglePay extends AbstractApplications {
    public GooglePay() {
        payment = new CardPayment();
    }
}
