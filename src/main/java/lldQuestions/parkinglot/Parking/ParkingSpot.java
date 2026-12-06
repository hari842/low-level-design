package lldQuestions.parkinglot.Parking;

import lldQuestions.parkinglot.Vehicle.Vehicle;

public abstract class ParkingSpot {

    private int spotNumber;
    private boolean isOccupied;
    private Vehicle vehicle;
    private String spotType;

    public ParkingSpot(int spotNumber ,String spotType)
    {
        this.spotNumber = spotNumber;
        this.isOccupied = false;
        this.spotType = spotType;
    }

    public boolean isOccupied()
    {
        return isOccupied;
    }

    public abstract boolean canParkVehicle(Vehicle vehicle);

    public void parkVehicle(Vehicle vehicle)
    {
        if(isOccupied)
        {
         throw new IllegalStateException("Spot is already occupied.");
        }

        if(!canParkVehicle(vehicle))
        {
            throw new IllegalStateException("Spot not suitable for parking.");
        }

        this.isOccupied = true;
        this.vehicle = vehicle;
    }


        public void vacate(Vehicle vehicle)
        {
            if(!isOccupied)
            {
                throw new IllegalStateException("Spot is already occupied.");
            }
            this.vehicle = null;
            this.isOccupied = false;

        }


    public String getSpotType()
    {
        return spotType;
    }

        public int getSpotNumber()
    {
        return spotNumber;
    }




    
}
