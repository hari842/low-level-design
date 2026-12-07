package lldQuestions.practice.parkingLotPractice.Vehicle;

import lldQuestions.practice.parkingLotPractice.Enums.VehicleType;
import lldQuestions.practice.parkingLotPractice.FeeStrategy.FeeStrategy;

public class Bike extends Vehicle {

public Bike(String licensePlate, FeeStrategy feeStrategy) {
        super(licensePlate, VehicleType.BIKE, feeStrategy);
    }

}
