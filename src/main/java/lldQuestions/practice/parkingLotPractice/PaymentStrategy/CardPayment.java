package lldQuestions.practice.parkingLotPractice.PaymentStrategy;


public class CardPayment implements PaymentStrategy{

public CardPayment() {
        //TODO Auto-generated constructor stub
    }

    @Override 
    public void pay()
    {
        System.out.println("CARD PAYMENT");
    }
    
}
