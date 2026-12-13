package patterns.creationalDesignPatterns.mediator;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class HariTheMediator implements IMediator {

    private final List<Bidder> bidders = new ArrayList<>();

    @Override
    public void registerBidder(Bidder bidder) {
        Objects.requireNonNull(bidder, "Bidder must not be null");
        if (!bidders.contains(bidder)) {
            bidders.add(bidder);
        }
    }

    @Override
    public void placeBid(Bidder bidder, int money) {
        Objects.requireNonNull(bidder, "Bidder must not be null");
        if (money <= 0) {
            throw new IllegalArgumentException("Bid amount must be greater than zero");
        }

        for (Bidder notifiedBidder : bidders) {
            if (notifiedBidder != bidder) {
                System.out.println(notifiedBidder.getName()
                        + " got notified: " + bidder.getName()
                        + " placed a bid of " + money);
            }
        }
    }
}
