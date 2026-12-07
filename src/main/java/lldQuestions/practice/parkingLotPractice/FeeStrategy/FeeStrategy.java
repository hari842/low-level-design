package lldQuestions.practice.parkingLotPractice.FeeStrategy;

import lldQuestions.practice.parkingLotPractice.Enums.DurationType;
import lldQuestions.practice.parkingLotPractice.Enums.VehicleType;

public interface FeeStrategy {

double calculateFee(int duration, DurationType durationType, VehicleType vehicleType);
}