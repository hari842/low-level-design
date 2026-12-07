package lldQuestions.practice.parkingLotPractice.Vehicle;

import java.util.Objects;

import lldQuestions.practice.parkingLotPractice.Enums.DurationType;
import lldQuestions.practice.parkingLotPractice.Enums.VehicleType;
import lldQuestions.practice.parkingLotPractice.FeeStrategy.FeeStrategy;

public abstract class Vehicle {

    private final String licensePlate;
    private final VehicleType vehicleType;
    private final FeeStrategy feeStrategy;

    protected Vehicle(String licensePlate, VehicleType vehicleType, FeeStrategy feeStrategy) {
        if (licensePlate == null || licensePlate.isBlank()) {
            throw new IllegalArgumentException("License plate cannot be blank.");
        }
        this.licensePlate = licensePlate;
        this.vehicleType = Objects.requireNonNull(vehicleType, "Vehicle type cannot be null.");
        this.feeStrategy = Objects.requireNonNull(feeStrategy, "Fee strategy cannot be null.");
    }

    public String getLicensePlate() {
        return licensePlate;
    }

    public VehicleType getVehicleType() {
        return vehicleType;
    }

    public double calculateFee(int duration, DurationType durationType) {
        return feeStrategy.calculateFee(duration, durationType, vehicleType);
    }
}
