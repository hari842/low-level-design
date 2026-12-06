package lldQuestions.parkingLotPractice.Vehicle;

import lldQuestions.parkingLotPractice.Enums.VehicleType;
import lldQuestions.parkingLotPractice.FeeStrategy.FeeStrategy;

public class Bike extends Vehicle {

public Bike(String licensePlate, FeeStrategy feeStrategy) {
        super(licensePlate, VehicleType.BIKE, feeStrategy);
    }

}
