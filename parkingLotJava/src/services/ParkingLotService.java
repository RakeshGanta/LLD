package parkingLotJava.src.services;

import parkingLotJava.src.models.*;
import parkingLotJava.src.strategies.SpotAllocationStrategy;
import parkingLotJava.src.strategies.FirstAvailableStrategy;

public class ParkingLotService {
    
    private ParkingLot parkingLot;
    private SpotAllocationStrategy allocationStrategy;
    
    // Private constructor prevents instantiation
    private ParkingLotService() {
        // Default strategy
        this.allocationStrategy = new FirstAvailableStrategy();
    }
    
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

    // Set allocation strategy (Strategy Pattern - runtime behavior change)
    public void setAllocationStrategy(SpotAllocationStrategy strategy) {
        this.allocationStrategy = strategy;
    }
    
    // Park a vehicle - uses the configured strategy
    public synchronized Ticket parkVehicle(Vehicle vehicle) {
        if (parkingLot == null) {
            throw new IllegalStateException("Parking lot not initialized");
        }
        
        // Use strategy to find available spot
        ParkingSpot parkingSpot = allocationStrategy.findAvailableSpot(
            parkingLot.getFloors(), 
            vehicle
        );
        
        if (parkingSpot != null) {
            parkingSpot.assignVehicle(vehicle);
            return new Ticket(vehicle, parkingSpot);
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
