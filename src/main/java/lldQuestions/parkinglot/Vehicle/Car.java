package lldQuestions.parkinglot.Vehicle;

import lldQuestions.parkinglot.CommonEnums.VehicleType;
import lldQuestions.parkinglot.ParkingFeeStrategy.IParkingFeeStrategy;

public class Car extends Vehicle{
    
    public Car(VehicleType vehicleType, String licensePlate ,IParkingFeeStrategy parkingFeeStrategy)
    {
        super(vehicleType,licensePlate,parkingFeeStrategy);
    }
    
}
