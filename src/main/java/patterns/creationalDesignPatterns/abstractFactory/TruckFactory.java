package patterns.creationalDesignPatterns.abstractFactory;

public class TruckFactory implements IVehicleFactory {

    @Override
    public IVehicle createVehicle()
    {
        return new Truck();
    }
    
}
