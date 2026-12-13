package patterns.creationalDesignPatterns.mediator;

public class MediatorDesignPattern {
    public static void main(String[] args) {
        IMediator mediator = new HariTheMediator();
        Bidder bidder1 = new Bidder("Hari", mediator);
        Bidder bidder2 = new Bidder("Chandra", mediator);
        Bidder bidder3 = new Bidder("Prasad", mediator);

        mediator.registerBidder(bidder1);
        mediator.registerBidder(bidder2);
        mediator.registerBidder(bidder3);

        bidder1.placeBid(100);
        bidder2.placeBid(200);
        bidder3.placeBid(300);
    }
}
