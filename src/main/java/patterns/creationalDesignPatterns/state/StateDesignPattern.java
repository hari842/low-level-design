package patterns.creationalDesignPatterns.state;

public class StateDesignPattern {
    public static void main(String[] args) {
        StateObject trafficLight = new StateObject();

        for (int i = 0; i < 6; i++) {
            System.out.println(trafficLight.getCurrentState());
            trafficLight.next();
        }
    }
}
