package lldQuestions.practice.parkingLotPractice.Vehicle;

import lldQuestions.practice.parkingLotPractice.Enums.VehicleType;
import lldQuestions.practice.parkingLotPractice.FeeStrategy.FeeStrategy;

public class Car extends Vehicle {

    public Car(String licensePlate, FeeStrategy feeStrategy) {
        super(licensePlate, VehicleType.CAR, feeStrategy);
    }
}
