package parkingLotJava.src;

import parkingLotJava.src.enums.VehicleType;
import parkingLotJava.src.models.*;
import parkingLotJava.src.services.ParkingLotService;

import java.util.ArrayList;
import java.util.List;

public class Main {
    
    public static void main(String[] args) {
        // Step 1: Create parking spots for each floor
        List<ParkingSpot> floor1Spots = createParkingSpots(1, 10, 5);
        List<ParkingSpot> floor2Spots = createParkingSpots(2, 10, 5);
        List<ParkingSpot> floor3Spots = createParkingSpots(3, 10, 5);
        
        // Step 2: Create floors
        Floor floor1 = new Floor(1, floor1Spots);
        Floor floor2 = new Floor(2, floor2Spots);
        Floor floor3 = new Floor(3, floor3Spots);
        
        List<Floor> floors = new ArrayList<>();
        floors.add(floor1);
        floors.add(floor2);
        floors.add(floor3);
        
        // Step 3: Create parking lot
        ParkingLot parkingLot = new ParkingLot(1, "Downtown Parking", 3, floors);
        
        // Step 4: Initialize the Singleton service
        ParkingLotService service = ParkingLotService.getInstance();
        service.initializeParkingLot(parkingLot);
        
        System.out.println("=== Parking Lot System Initialized ===");
        System.out.println("Name: " + parkingLot.getName());
        System.out.println("Total Floors: " + parkingLot.getTotalFloors());
        System.out.println();
        
        // Step 5: Demo - Park vehicles
        System.out.println("=== Parking Vehicles ===");
        
        Vehicle car1 = new Vehicle("KA-01-1234", VehicleType.FOUR_WHEELER);
        Ticket ticket1 = service.parkVehicle(car1);
        if (ticket1 != null) {
            System.out.println(" Car " + car1.getVehicleNumber() + " parked successfully!");
            System.out.println("  Ticket Number: " + ticket1.getTicketNumber());
        } else {
            System.out.println(" No available spot for car " + car1.getVehicleNumber());
        }
        
        Vehicle bike1 = new Vehicle("KA-02-5678", VehicleType.TWO_WHEELER);
        Ticket ticket2 = service.parkVehicle(bike1);
        if (ticket2 != null) {
            System.out.println(" Bike " + bike1.getVehicleNumber() + " parked successfully!");
            System.out.println("  Ticket Number: " + ticket2.getTicketNumber());
        } else {
            System.out.println(" No available spot for bike " + bike1.getVehicleNumber());
        }
        
        Vehicle car2 = new Vehicle("KA-03-9999", VehicleType.FOUR_WHEELER);
        Ticket ticket3 = service.parkVehicle(car2);
        if (ticket3 != null) {
            System.out.println(" Car " + car2.getVehicleNumber() + " parked successfully!");
            System.out.println("  Ticket Number: " + ticket3.getTicketNumber());
        } else {
            System.out.println(" No available spot for car " + car2.getVehicleNumber());
        }
        
        System.out.println();
        
        // Step 6: Simulate some time passing
        try {
            System.out.println("=== Waiting 2 seconds... ===");
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        
        // Step 7: Demo - Unpark vehicles
        System.out.println();
        System.out.println("=== Unparking Vehicles ===");
        
        if (ticket1 != null) {
            double fee1 = service.unparkVehicle(ticket1);
            System.out.println(" Car " + car1.getVehicleNumber() + " unparked!");
            System.out.println("  Parking Fee: $" + fee1);
        }
        
        if (ticket2 != null) {
            double fee2 = service.unparkVehicle(ticket2);
            System.out.println(" Bike " + bike1.getVehicleNumber() + " unparked!");
            System.out.println("  Parking Fee: $" + fee2);
        }
        
        System.out.println();
        System.out.println("=== Parking Lot Demo Complete ===");
    }
    
    // Helper method to create parking spots
    private static List<ParkingSpot> createParkingSpots(int floorNumber, int twoWheelerSpots, int fourWheelerSpots) {
        List<ParkingSpot> spots = new ArrayList<>();
        
        // Create two-wheeler spots
        for (int i = 1; i <= twoWheelerSpots; i++) {
            int spotNumber = (floorNumber * 100) + i;
            spots.add(new ParkingSpot(spotNumber, VehicleType.TWO_WHEELER, true, null));
        }
        
        // Create four-wheeler spots
        for (int i = 1; i <= fourWheelerSpots; i++) {
            int spotNumber = (floorNumber * 100) + 50 + i;
            spots.add(new ParkingSpot(spotNumber, VehicleType.FOUR_WHEELER, true, null));
        }
        
        return spots;
    }
}
