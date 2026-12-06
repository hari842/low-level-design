package lldQuestions.parkinglot;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

import lldQuestions.parkinglot.CommonEnums.DurationType;
import lldQuestions.parkinglot.CommonEnums.VehicleType;
import lldQuestions.parkinglot.Parking.BikeParkingSpot;
import lldQuestions.parkinglot.Parking.CarParkingSpot;
import lldQuestions.parkinglot.Parking.ParkingLot;
import lldQuestions.parkinglot.Parking.ParkingSpot;
import lldQuestions.parkinglot.ParkingFeeStrategy.DailyParkingFeeStrategy;
import lldQuestions.parkinglot.ParkingFeeStrategy.HourlyParkingFeeStrategy;
import lldQuestions.parkinglot.ParkingFeeStrategy.IParkingFeeStrategy;
import lldQuestions.parkinglot.PaymentStrategy.CardPayment;
import lldQuestions.parkinglot.PaymentStrategy.CashPayment;
import lldQuestions.parkinglot.PaymentStrategy.IPaymentStrategy;
import lldQuestions.parkinglot.PaymentStrategy.Payment;
import lldQuestions.parkinglot.Vehicle.Vehicle;
import lldQuestions.parkinglot.Vehicle.VehicleFactory;

public class Main {
    public static void main(String[] args)
    {
        System.out.println("=== Parking Lot Execution Started ===");

        // First Create Spots
        List<ParkingSpot> spots = new ArrayList<>();
        spots.add(new CarParkingSpot(1 , "Car"));
        spots.add(new CarParkingSpot(2 , "Car"));
        spots.add(new BikeParkingSpot(3 , "Bike"));
        spots.add(new BikeParkingSpot(4 , "Bike"));
        System.out.println("Created 4 parking spots: 2 car and 2 bike.");



        // Create a parkingLot
        ParkingLot parkingLot = new ParkingLot(spots);


        // Create Fee Stratgies
        IParkingFeeStrategy hourlyParkingFeeStrategy = new HourlyParkingFeeStrategy();

        IParkingFeeStrategy dailyParkingFeeStrategy = new DailyParkingFeeStrategy();
        System.out.println("Configured hourly and daily parking fee strategies.");

        // Create Vehicles

        Vehicle car1 = VehicleFactory.createVehicle(VehicleType.CAR, "MH12KA7777", hourlyParkingFeeStrategy);
        Vehicle car2 = VehicleFactory.createVehicle(VehicleType.CAR, "MH12KA7778", hourlyParkingFeeStrategy);


        Vehicle bike1 = VehicleFactory.createVehicle(VehicleType.BIKE, "KA12MH7777", dailyParkingFeeStrategy);
        Vehicle bike2 = VehicleFactory.createVehicle(VehicleType.BIKE, "KA12MH7778", dailyParkingFeeStrategy);


        // park vehicles
        System.out.println("\n--- Parking vehicles ---");
        ParkingSpot carSpot = parkingLot.parkVehicle(car1);
        ParkingSpot bikeSpot = parkingLot.parkVehicle(bike1);

        ParkingSpot carSpot2 = parkingLot.parkVehicle(car2);
        ParkingSpot bikeSpot2 = parkingLot.parkVehicle(bike2);


        Scanner scanner = new Scanner(System.in);
        System.out.println("Select payment method for your vehicle:");
        System.out.println("1. Credit Card");
        System.out.println("2. Cash");
        int paymentMethod = scanner.nextInt();
        System.out.println("Payment method selected: " + paymentMethod);
        // Process payments using Strategy Patterns
        if (carSpot != null) {
            // Calculate fee using the specific strategy for the vehicle
            System.out.println("\nProcessing car payment:");
            double carFee = car1.calculateFee(2, DurationType.HOUR);
            System.out.println("License plate: " + car1.getLicensePlate());
            IPaymentStrategy carPaymentStrategy =
                    getPaymentStrategy(paymentMethod, carFee);
            Payment payment = new Payment(carFee,carPaymentStrategy);
            payment.processPayment();
            parkingLot.vacateSpot(carSpot, car1);
        }
        if (bikeSpot != null) {
            // Calculate fee using the specific strategy for the vehicle
            System.out.println("\nProcessing bike payment:");
            double bikeFee = bike1.calculateFee(3, DurationType.HOUR);
            System.out.println("License plate: " + bike1.getLicensePlate());
            IPaymentStrategy bikePaymentStrategy =
                    getPaymentStrategy(paymentMethod, bikeFee);
            Payment payment = new Payment(bikeFee,bikePaymentStrategy);
            payment.processPayment();
            parkingLot.vacateSpot(bikeSpot, bike1);
        }
        scanner.close();
        System.out.println("\n=== Parking Lot Execution Completed ===");
    }
    private static IPaymentStrategy getPaymentStrategy(
            int paymentMethod, double fee) {
        switch (paymentMethod) {
            case 1:
                System.out.println("Using Card Payment strategy.");
                return new CardPayment(fee);
            case 2:
                System.out.println("Using Cash Payment strategy.");
                return new CashPayment(fee);
            default:
                System.out.println("Invalid choice! Default to Credit card payment.");
                return new CardPayment(fee);
        }
    }
}