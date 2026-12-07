package lldQuestions.practice.parkingLotPractice.PaymentStrategy;

public class CashPayment implements PaymentStrategy{

    @Override 
    public void pay()
    {
        System.out.println("CASH PAYMENT");
    }
    
}
