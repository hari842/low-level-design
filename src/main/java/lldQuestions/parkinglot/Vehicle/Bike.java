package lldQuestions.parkinglot.Vehicle;

import lldQuestions.parkinglot.CommonEnums.VehicleType;
import lldQuestions.parkinglot.ParkingFeeStrategy.IParkingFeeStrategy;

public class Bike extends Vehicle{
    
    public Bike(VehicleType vehicleType, String licensePlate ,IParkingFeeStrategy parkingFeeStrategy)
    {
        super(vehicleType,licensePlate,parkingFeeStrategy);
    }
    
}
