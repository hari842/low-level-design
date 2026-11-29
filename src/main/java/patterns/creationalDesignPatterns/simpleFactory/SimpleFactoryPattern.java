package patterns.creationalDesignPatterns.simpleFactory;


public class SimpleFactoryPattern {
    public static void main(String[] args) {


        VehicleFactory vehicleFactory = new VehicleFactory();
        IVehicle car = vehicleFactory.createVehicle("CAR");
        car.start();
        car.stop();

        IVehicle truck = vehicleFactory.createVehicle("TRUCK");
        truck.start();
        truck.stop();

  
    }
}
