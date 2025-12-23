package parkingLotJava.src.strategies;

import parkingLotJava.src.models.Floor;
import parkingLotJava.src.models.ParkingSpot;
import parkingLotJava.src.models.Vehicle;
import parkingLotJava.src.services.FloorService;

import java.util.List;

/**
 * First Available Strategy: Scans floors in order and returns first available spot
 * Simple and fast allocation
 */
public class FirstAvailableStrategy implements SpotAllocationStrategy {
    
    private FloorService floorService;
    
    public FirstAvailableStrategy() {
        this.floorService = new FloorService();
    }
    
    @Override
    public ParkingSpot findAvailableSpot(List<Floor> floors, Vehicle vehicle) {
        // Scan each floor in order
        for (Floor floor : floors) {
            ParkingSpot spot = floorService.findAvailableSpot(floor, vehicle);
            if (spot != null) {
                return spot;  // Return first available spot found
            }
        }
        return null;  // No available spot
    }
}
