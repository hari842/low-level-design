package lldQuestions.parkinglot.ParkingFeeStrategy;

import lldQuestions.parkinglot.CommonEnums.DurationType;

public interface IParkingFeeStrategy {

double calculateFee( int duration, DurationType durationType);
    
}
