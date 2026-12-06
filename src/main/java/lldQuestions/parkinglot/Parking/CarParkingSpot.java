package lldQuestions.parkinglot.Parking;

import lldQuestions.parkinglot.CommonEnums.VehicleType;
import lldQuestions.parkinglot.Vehicle.Vehicle;

public class CarParkingSpot extends ParkingSpot
{

    public CarParkingSpot(int spotNumber , String spotType)
    {
        super(spotNumber, spotType);
    }

    @Override
    public boolean canParkVehicle(Vehicle vehicle)
    {
        return vehicle.getVehicleType() == VehicleType.CAR;
    }
    
}
