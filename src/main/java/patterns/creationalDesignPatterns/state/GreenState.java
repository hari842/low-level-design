package patterns.creationalDesignPatterns.state;

public class GreenState implements StateContext {

    @Override
    public String getName() {
        return "GREEN";
    }

    @Override
    public StateContext next() {
        return new RedState();
    }
}
