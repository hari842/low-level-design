package lldQuestions.parkingLotPractice.FeeStrategy;

import lldQuestions.parkingLotPractice.Enums.DurationType;
import lldQuestions.parkingLotPractice.Enums.VehicleType;

public class HourFeeStrategy implements FeeStrategy {

    @Override
    public double calculateFee(int duration, DurationType durationType, VehicleType vehicleType) {
        return duration * 9.99;
    }
}