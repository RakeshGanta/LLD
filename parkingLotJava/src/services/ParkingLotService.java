package parkingLotJava.src.services;

import parkingLotJava.src.models.*;

public class ParkingLotService {
    
    private ParkingLot parkingLot;
    
    // Private constructor prevents instantiation
    private ParkingLotService() {}
    
    // Bill Pugh Singleton - thread-safe, lazy initialization
    private static class SingletonHelper {
        private static final ParkingLotService INSTANCE = new ParkingLotService();
    }
    
    public static ParkingLotService getInstance() {
        return SingletonHelper.INSTANCE;
    }
    
    // Initialize parking lot (call this once at startup)
    public void initializeParkingLot(ParkingLot parkingLot) {
        if (this.parkingLot == null) {
            this.parkingLot = parkingLot;
        }
    }
    
    // Park a vehicle - moved from ParkingLot model
    public synchronized Ticket parkVehicle(Vehicle vehicle) {
        if (parkingLot == null) {
            throw new IllegalStateException("Parking lot not initialized");
        }
        
        for (Floor floor : parkingLot.getFloors()) {
            ParkingSpot parkingSpot = floor.findAvailableSpot(vehicle);
            if (parkingSpot != null) {
                parkingSpot.assignVehicle(vehicle);
                return new Ticket(vehicle, parkingSpot);
            }
        }
        
        // No available spot found
        return null;
    }
    
    // Unpark a vehicle and calculate fee
    public synchronized double unparkVehicle(Ticket ticket) {
        if (parkingLot == null) {
            throw new IllegalStateException("Parking lot not initialized");
        }
        
        // Release the parking spot
        ParkingSpot spot = ticket.getParkingSpot();
        spot.unassignVehicle();
        
        // Calculate parking fee
        double fee = calculateParkingFee(ticket);
        
        return fee;
    }
    
    // Calculate parking fee based on duration
    private double calculateParkingFee(Ticket ticket) {
        // Simple fee calculation: $2 per hour
        long durationInSeconds = ticket.getParkingDuration();
        long hours = (durationInSeconds / 3600) + 1; // Round up
        return hours * 2.0;
    }
}
