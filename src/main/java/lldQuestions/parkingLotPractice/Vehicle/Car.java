package lldQuestions.parkingLotPractice.Vehicle;

import lldQuestions.parkingLotPractice.Enums.VehicleType;
import lldQuestions.parkingLotPractice.FeeStrategy.FeeStrategy;

public class Car extends Vehicle {

    public Car(String licensePlate, FeeStrategy feeStrategy) {
        super(licensePlate, VehicleType.CAR, feeStrategy);
    }
}
