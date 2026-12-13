package patterns.creationalDesignPatterns.state;

public class StateObject {

    private StateContext stateContext;

    public StateObject() {
        this.stateContext = new RedState();
    }

    public String getCurrentState() {
        return stateContext.getName();
    }

    public void next() {
        stateContext = stateContext.next();
    }
}
