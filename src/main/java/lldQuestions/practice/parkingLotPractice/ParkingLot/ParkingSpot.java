package lldQuestions.practice.parkingLotPractice.ParkingLot;

import java.util.Objects;

import lldQuestions.practice.parkingLotPractice.Enums.VehicleType;
import lldQuestions.practice.parkingLotPractice.Vehicle.Vehicle;

public abstract class ParkingSpot {

    private final int spotNumber;
    private final VehicleType type;
    private Vehicle vehicle;
    protected boolean isOccupied;

    protected ParkingSpot(int spotNumber, VehicleType type) {
        this.spotNumber = spotNumber;
        this.type = Objects.requireNonNull(type, "Spot type cannot be null.");
        this.isOccupied = false;
    }

    public boolean isOccupied()
    {
        return isOccupied;
    }


        public String getType()
    {
        return type.toString();
    }

    public void parkVehicle(Vehicle vehicle)
    {
        if(isOccupied)
        {
            throw new IllegalStateException("Already Occupied");
        }

        if(!type.toString().equalsIgnoreCase(vehicle.getVehicleType().toString()))
                    {
            throw new IllegalStateException("Already Occupied");
        }

        this.vehicle = vehicle;
        this.isOccupied = true;
    }

    public void setIsOccupied()
    {
    this.isOccupied = false;
    this.vehicle = null;
    }





}
