package patterns.creationalDesignPatterns.state;

public class RedState implements StateContext {

    @Override
    public String getName() {
        return "RED";
    }

    @Override
    public StateContext next() {
        return new YellowState();
    }
}
