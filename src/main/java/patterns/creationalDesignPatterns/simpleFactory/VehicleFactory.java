package patterns.creationalDesignPatterns.simpleFactory;

public class VehicleFactory{

    IVehicle vehicle;

    public IVehicle createVehicle(String vehicleType)
    {
        if(vehicleType.equals("CAR"))
        {
            vehicle = new Car();

        }
        else{
            vehicle = new Truck();
        }
        return vehicle;
    }



}