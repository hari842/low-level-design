package lldQuestions.practice.parkingLotPractice.FeeStrategy;

import lldQuestions.practice.parkingLotPractice.Enums.DurationType;
import lldQuestions.practice.parkingLotPractice.Enums.VehicleType;

public class HourFeeStrategy implements FeeStrategy {

    @Override
    public double calculateFee(int duration, DurationType durationType, VehicleType vehicleType) {
        return duration * 9.99;
    }
}