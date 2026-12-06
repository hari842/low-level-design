package lldQuestions.parkinglot.ParkingFeeStrategy;

import lldQuestions.parkinglot.CommonEnums.DurationType;

public class HourlyParkingFeeStrategy  implements IParkingFeeStrategy{

    @Override 
    public double  calculateFee(int duration, DurationType durationType){
        return 9.99;
    }
    
}
