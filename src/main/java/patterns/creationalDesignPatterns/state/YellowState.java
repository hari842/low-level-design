package patterns.creationalDesignPatterns.state;

public class YellowState implements StateContext {

    @Override
    public String getName() {
        return "YELLOW";
    }

    @Override
    public StateContext next() {
        return new GreenState();
    }
}
