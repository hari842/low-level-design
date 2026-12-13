package patterns.creationalDesignPatterns.mediator;

public interface IMediator {
    void registerBidder(Bidder bidder);
    void placeBid(Bidder bidder , int amount);
    
}
