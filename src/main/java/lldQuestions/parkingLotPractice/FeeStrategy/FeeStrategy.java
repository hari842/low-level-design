package lldQuestions.parkingLotPractice.FeeStrategy;

import lldQuestions.parkingLotPractice.Enums.DurationType;
import lldQuestions.parkingLotPractice.Enums.VehicleType;

public interface FeeStrategy {

double calculateFee(int duration, DurationType durationType, VehicleType vehicleType);
}