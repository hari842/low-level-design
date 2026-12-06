package lldQuestions.parkingLot;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.ApplicationContext;

@SpringBootTest
class ParkingLotApplicationTest {

    @Autowired
    private ApplicationContext applicationContext;

    @Test
    void startsWithParkingStrategiesRegistered() {
        assertTrue(applicationContext.containsBean("hourlyFeeParking"));
        assertTrue(applicationContext.containsBean("daysFeeParking"));
        assertTrue(applicationContext.containsBean("cardPayment"));
        assertTrue(applicationContext.containsBean("cashPayment"));
    }
}
