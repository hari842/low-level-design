package patterns.creationalDesignPatterns.abstractFactory;

public class AbstractFactoryPattern {
    public static void main(String[] args){

        IVehicleFactory carFactory = new CarFactory();
        IVehicle car = carFactory.createVehicle();
        car.start();
        car.stop();


        IVehicleFactory truckFactory = new TruckFactory();
        IVehicle truck = truckFactory.createVehicle();
        truck.start();
        truck.stop();


        IVehicleFactory bikeFactory = new BikeFactory();
        IVehicle bike = bikeFactory.createVehicle();
        bike.start();
        bike.stop();
    }
}
