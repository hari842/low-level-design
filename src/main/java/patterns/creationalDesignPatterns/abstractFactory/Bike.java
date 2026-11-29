package patterns.creationalDesignPatterns.abstractFactory;

public class Bike implements IVehicle{

        @Override 
    public void start(){
        System.out.println(" Bike Started");
    }

        @Override 
    public void stop(){
        System.out.println(" Bike Stopped");
    }
}
