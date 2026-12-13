package patterns.creationalDesignPatterns.mediator;

import java.util.Objects;

public class Bidder {

    private final String name;
    
    private final IMediator mediator;

    public Bidder(String name, IMediator mediator) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Bidder name must not be blank");
        }
        this.name = name;
        this.mediator = Objects.requireNonNull(mediator, "Mediator must not be null");
    }

    public void placeBid(int money) {
        if (money <= 0) {
            throw new IllegalArgumentException("Bid amount must be greater than zero");
        }
        mediator.placeBid(this, money);
    }

    public String getName() {
        return this.name;
    }
}
