package lldQuestions.parkinglot.Vehicle;

import lldQuestions.parkinglot.CommonEnums.DurationType;
import lldQuestions.parkinglot.CommonEnums.VehicleType;
import lldQuestions.parkinglot.ParkingFeeStrategy.IParkingFeeStrategy;


public abstract class Vehicle {
    private final VehicleType vehicleType;
    private final String licensePlate;
    private final IParkingFeeStrategy parkingFeeStrategy;


    public Vehicle(VehicleType vehicleType, String licensePlate ,IParkingFeeStrategy parkingFeeStrategy )
    {
        this.vehicleType = vehicleType;
        this.licensePlate = licensePlate;
        this.parkingFeeStrategy = parkingFeeStrategy;
    }


    public VehicleType getVehicleType()
    {
        return vehicleType;
    }

    public String getLicensePlate()
    {
        return licensePlate;
    }

    public double calculateFee(int duration, DurationType durationType)
    {
        System.out.println("Calculating " + vehicleType + " parking fee for "
                + duration + " " + durationType.toString().toLowerCase());
        double fee = parkingFeeStrategy.calculateFee(duration, durationType);
        System.out.println("Calculated fee: $" + fee);
        return fee;
    }





    
}
