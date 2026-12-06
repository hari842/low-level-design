package lldQuestions.parkinglot.Parking;

import java.util.List;
import lldQuestions.parkinglot.Vehicle.Vehicle;

public class ParkingLot {

    List<ParkingSpot> parkingSpots;


    public ParkingLot(List<ParkingSpot> parkingSpots)
    {
        this.parkingSpots=parkingSpots;
    }


    public ParkingSpot findAvailableSpotToPark(Vehicle vehicle)
    {
    System.out.println("Searching for an available "
            + vehicle.getVehicleType() + " spot...");
    for(ParkingSpot spot : parkingSpots)
        {
            if(!spot.isOccupied() && spot.getSpotType().equalsIgnoreCase(vehicle.getVehicleType().toString()))
            {
                System.out.println("Found available spot "
                        + spot.getSpotNumber());
                return spot;
            }
        }
        return null;
    }


    public ParkingSpot parkVehicle(Vehicle vehicle)
    {
        ParkingSpot spot = findAvailableSpotToPark(vehicle);
        if(spot != null)
        {
        spot.parkVehicle(vehicle);
                   System.out.println(
                    "Vehicle parked successfully in spot: " + spot.getSpotNumber());
        }
        else
        {
            throw new IllegalStateException("No Spot to Park");
        }
        return spot;
    }

    public void vacateVehicle(ParkingSpot spot , Vehicle vehicle)
    {
        if(spot != null && spot.isOccupied() && spot.getSpotType().equalsIgnoreCase(vehicle.getVehicleType().toString()))
        {
            spot.vacate(vehicle);
            
                   System.out.println(
                    "Vehicle vacated successfully in spot: " + spot.getSpotNumber());
            

        }
        else {
            System.out.println("Invalid operation! Either the spot is already vacant "
                    + "or the vehicle does not match.");
        }
    }

    public void vacateSpot(ParkingSpot spot, Vehicle vehicle) {
        vacateVehicle(spot, vehicle);
    }
}
