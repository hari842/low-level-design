package lldQuestions.practice.parkingLotPractice.ParkingLot;

import java.util.List;
import java.util.Objects;

import lldQuestions.practice.parkingLotPractice.Vehicle.Vehicle;


public class ParkingLot {

    private final List<ParkingSpot> spots;

    public ParkingLot(List<ParkingSpot> spots) {
        this.spots = List.copyOf(Objects.requireNonNull(spots, "Spots cannot be null."));
    }


    public ParkingSpot findAvailableParkingSpot(Vehicle vehicle)
    {
        for(ParkingSpot spot : spots)
        {
            if((!spot.isOccupied()) && spot.getType().equalsIgnoreCase(vehicle.getVehicleType().toString()))
            {
                return spot;
            }
        }
        return null;
    }
    public ParkingSpot parkVehicle(Vehicle vehicle)
    {
        ParkingSpot spot = findAvailableParkingSpot(vehicle);

        if(spot != null)
        {
            spot.parkVehicle(vehicle);
        }
        return spot;

    }

    public void vacateSpot(ParkingSpot parkingSpot , Vehicle vehicle){
        if(!parkingSpot.isOccupied)
        {
            throw new IllegalArgumentException("Its empty");
        }
        parkingSpot.setIsOccupied();
    }
}
