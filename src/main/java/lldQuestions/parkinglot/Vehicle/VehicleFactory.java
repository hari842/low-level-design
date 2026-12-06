package lldQuestions.parkinglot.Vehicle;

import lldQuestions.parkinglot.CommonEnums.VehicleType;
import lldQuestions.parkinglot.ParkingFeeStrategy.IParkingFeeStrategy;

public class VehicleFactory {

public static Vehicle createVehicle(VehicleType vehicleType, String licensePlate ,IParkingFeeStrategy parkingFeeStrategy){
        Vehicle vehicle = null;
        if(vehicleType.toString().equalsIgnoreCase("Car"))
        {
            vehicle = new Car(vehicleType,licensePlate,parkingFeeStrategy);
        }
        else if((vehicleType.toString()).equalsIgnoreCase("Bike"))
        {
            vehicle = new Bike(vehicleType,licensePlate,parkingFeeStrategy);
        }
        System.out.println("Created " + vehicleType + " vehicle with license plate "
                + licensePlate);
        return vehicle;
    }
    
}
