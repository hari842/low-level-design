package patterns.creationalDesignPatterns.state;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class StateObjectTest {

    @Test
    void cyclesThroughStatesAndReturnsToRed() {
        StateObject trafficLight = new StateObject();

        assertEquals("RED", trafficLight.getCurrentState());
        trafficLight.next();
        assertEquals("YELLOW", trafficLight.getCurrentState());
        trafficLight.next();
        assertEquals("GREEN", trafficLight.getCurrentState());
        trafficLight.next();
        assertEquals("RED", trafficLight.getCurrentState());
    }
}
