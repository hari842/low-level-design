package patterns.creationalDesignPatterns.simpleFactory;

public class Truck implements IVehicle{
    @Override
    public void start()
    {
        System.out.println("Truck Started");
    }

        @Override
    public void stop()
    {
        System.out.println("Truck Stopped");
    }
}