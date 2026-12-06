package lldQuestions.parkinglot.ParkingFeeStrategy;

import lldQuestions.parkinglot.CommonEnums.DurationType;

public class DailyParkingFeeStrategy implements IParkingFeeStrategy {

        @Override 
    public double  calculateFee(int duration, DurationType durationType){
        return 9.99;
    }
    
}
