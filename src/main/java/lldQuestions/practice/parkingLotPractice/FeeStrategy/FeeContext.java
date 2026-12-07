package lldQuestions.practice.parkingLotPractice.FeeStrategy;

import java.util.Objects;

import lldQuestions.practice.parkingLotPractice.Enums.DurationType;
import lldQuestions.practice.parkingLotPractice.Enums.VehicleType;

public class FeeContext {

    private final FeeStrategy feeStrategy;

    public FeeContext(FeeStrategy feeStrategy) {
        this.feeStrategy = Objects.requireNonNull(feeStrategy, "Fee strategy cannot be null.");
    }

    public double calculateFee(int duration, DurationType durationType, VehicleType vehicleType) {
        return feeStrategy.calculateFee(duration, durationType, vehicleType);
    }
}