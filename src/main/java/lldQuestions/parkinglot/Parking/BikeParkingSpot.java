package lldQuestions.parkinglot.Parking;

import lldQuestions.parkinglot.CommonEnums.VehicleType;
import lldQuestions.parkinglot.Vehicle.Vehicle;

public class BikeParkingSpot extends ParkingSpot {

public BikeParkingSpot(int spotNumber , String spotType)
    {
        super(spotNumber, spotType);
    }

    @Override
    public boolean canParkVehicle(Vehicle vehicle)
    {
        return vehicle.getVehicleType() == VehicleType.BIKE;
    }
    
}
