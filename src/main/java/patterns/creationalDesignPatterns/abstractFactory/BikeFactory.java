package patterns.creationalDesignPatterns.abstractFactory;

public class BikeFactory implements IVehicleFactory{

    @Override
    public IVehicle createVehicle()
    {
        return new Bike();
    }
    
}
