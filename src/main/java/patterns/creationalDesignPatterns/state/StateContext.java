package patterns.creationalDesignPatterns.state;

public interface StateContext {

    String getName();

    StateContext next();
}
