package lldQuestions.parkingLotPractice.ParkingLot;

import lldQuestions.parkingLotPractice.Enums.VehicleType;

public class CarParkingSpot extends ParkingSpot {

    public CarParkingSpot(int number) {
        super(number, VehicleType.CAR);
    }
}
