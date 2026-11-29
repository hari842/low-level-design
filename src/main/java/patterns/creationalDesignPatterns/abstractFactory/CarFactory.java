package patterns.creationalDesignPatterns.abstractFactory;


public class CarFactory implements IVehicleFactory{


    @Override 
    public IVehicle createVehicle()
    {
       return new Car();
    }
    
}
