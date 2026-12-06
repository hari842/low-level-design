package lldQuestions.parkingLotPractice;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

import lldQuestions.parkingLotPractice.Enums.DurationType;
import lldQuestions.parkingLotPractice.FeeStrategy.DayFeeStrategy;
import lldQuestions.parkingLotPractice.FeeStrategy.FeeStrategy;
import lldQuestions.parkingLotPractice.FeeStrategy.HourFeeStrategy;
import lldQuestions.parkingLotPractice.ParkingLot.BikeParkingSpot;
import lldQuestions.parkingLotPractice.ParkingLot.CarParkingSpot;
import lldQuestions.parkingLotPractice.ParkingLot.ParkingLot;
import lldQuestions.parkingLotPractice.ParkingLot.ParkingSpot;
import lldQuestions.parkingLotPractice.PaymentStrategy.CardPayment;
import lldQuestions.parkingLotPractice.PaymentStrategy.CashPayment;
import lldQuestions.parkingLotPractice.PaymentStrategy.PaymentStrategy;
import lldQuestions.parkingLotPractice.Vehicle.Bike;
import lldQuestions.parkingLotPractice.Vehicle.Car;
import lldQuestions.parkingLotPractice.Vehicle.Vehicle;

public class Main {
    public static void main(String[] args) {
        System.out.println("=== Parking lot flow started ===");

        System.out.println("\n1. Creating parking spots...");
        List<ParkingSpot> spots = new ArrayList<>();
        spots.add(new BikeParkingSpot(1));
        spots.add(new BikeParkingSpot(2));
        spots.add(new CarParkingSpot(1));
        spots.add(new CarParkingSpot(2));
        System.out.println("Created " + spots.size() + " parking spots.");

        System.out.println("\n2. Creating parking lot...");
        ParkingLot lot = new ParkingLot(spots);
        System.out.println("Parking lot is ready.");

        System.out.println("\n3. Setting up fee strategies...");
        FeeStrategy hourFeeStrategy = new HourFeeStrategy();
        FeeStrategy dayFeeStrategy = new DayFeeStrategy();
        System.out.println("Hourly and daily fee strategies are ready.");

        System.out.println("\n4. Creating vehicles...");
        Vehicle bike1 = new Bike("BK12MH7777", hourFeeStrategy);
        Vehicle bike2 = new Bike("BK12MH7778", hourFeeStrategy);
        Vehicle car1 = new Car("CR12MH7777", dayFeeStrategy);
        Vehicle car2 = new Car("CR12MH7778", dayFeeStrategy);
        System.out.println("Created 2 bikes and 2 cars.");

        System.out.println("\n5. Parking vehicles...");
        ParkingSpot bikeSpot1 = lot.parkVehicle(bike1);
        printParkingResult(bike1, bikeSpot1);
        ParkingSpot bikeSpot2 = lot.parkVehicle(bike2);
        printParkingResult(bike2, bikeSpot2);
        ParkingSpot carSpot1 = lot.parkVehicle(car1);
        printParkingResult(car1, carSpot1);
        ParkingSpot carSpot2 = lot.parkVehicle(car2);
        printParkingResult(car2, carSpot2);

        // 6. Calculating Fee / Collecting Fee
        System.out.println("\n6. Selecting payment method...");
        Scanner scanner = new Scanner(System.in);
        System.out.println("Select payment method for your vehicle:");
        System.out.println("1. Credit Card");
        System.out.println("2. Cash");
        int paymentMethod = scanner.nextInt();
        System.out.println("Payment method selected: "
                + (paymentMethod == 1 ? "Credit Card" : paymentMethod == 2 ? "Cash" : "Invalid"));

        // Process payments using Strategy Patterns
        if (carSpot1 != null) {
            System.out.println("\nProcessing payment for car " + car1.getLicensePlate() + "...");
            double carFee = car1.calculateFee(2, DurationType.HOUR);
            System.out.println("Calculated parking fee: " + carFee);
            PaymentStrategy carPaymentStrategy =
                    getPaymentStrategy(paymentMethod, carFee);
            System.out.println("Paying with " + carPaymentStrategy.getClass().getSimpleName() + ".");
            carPaymentStrategy.pay();
            lot.vacateSpot(carSpot1, car1);
            System.out.println("Car " + car1.getLicensePlate() + " has left the parking lot.");
        } else {
            System.out.println("\nSkipping car payment: no parking spot was assigned.");
        }
        if (bikeSpot1 != null) {
            System.out.println("\nProcessing payment for bike " + bike1.getLicensePlate() + "...");
            double bikeFee = bike1.calculateFee(3, DurationType.HOUR);
            System.out.println("Calculated parking fee: " + bikeFee);
            PaymentStrategy bikePaymentStrategy =
                    getPaymentStrategy(paymentMethod, bikeFee);
            System.out.println("Paying with " + bikePaymentStrategy.getClass().getSimpleName() + ".");
            bikePaymentStrategy.pay();
            lot.vacateSpot(bikeSpot1, bike1);
            System.out.println("Bike " + bike1.getLicensePlate() + " has left the parking lot.");
        } else {
            System.out.println("\nSkipping bike payment: no parking spot was assigned.");
        }
        scanner.close();

        System.out.println("\n=== Parking lot flow completed ===");
    }

    private static void printParkingResult(Vehicle vehicle, ParkingSpot spot) {
        if (spot == null) {
            System.out.println("No available spot for " + vehicle.getLicensePlate() + ".");
        } else {
            System.out.println("Parked " + vehicle.getLicensePlate() + " successfully.");
        }
    }

    private static PaymentStrategy getPaymentStrategy(
            int paymentMethod, double fee) {
        switch (paymentMethod) {
            case 1:
                return new CardPayment();
            case 2:
                return new CashPayment();
            default:
                throw new IllegalArgumentException(
                        "Invalid payment method: " + paymentMethod);
        }
    }
}
