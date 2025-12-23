package parkingLotJava.src.strategies;

import parkingLotJava.src.models.Floor;
import parkingLotJava.src.models.ParkingSpot;
import parkingLotJava.src.models.Vehicle;
import parkingLotJava.src.services.FloorService;

import java.util.List;

/**
 * Nearest to Entrance Strategy: Picks lowest floor number, then lowest spot number
 * Assumes entrance is on floor 1 and lower spot numbers are closer to entrance
 */
public class NearestToEntranceStrategy implements SpotAllocationStrategy {
    
    private FloorService floorService;
    
    public NearestToEntranceStrategy() {
        this.floorService = new FloorService();
    }
    
    @Override
    public ParkingSpot findAvailableSpot(List<Floor> floors, Vehicle vehicle) {
        ParkingSpot nearestSpot = null;
        int lowestFloorNumber = Integer.MAX_VALUE;
        int lowestSpotNumber = Integer.MAX_VALUE;
        
        // Scan all floors to find the nearest available spot
        for (Floor floor : floors) {
            ParkingSpot spot = floorService.findNearestAvailableSpot(floor, vehicle);
            
            if (spot != null) {
                int currentFloorNumber = floor.getFloorNumber();
                int currentSpotNumber = spot.getSpotNumber();
                
                // Check if this spot is nearer than the current nearest
                if (currentFloorNumber < lowestFloorNumber || 
                    (currentFloorNumber == lowestFloorNumber && currentSpotNumber < lowestSpotNumber)) {
                    nearestSpot = spot;
                    lowestFloorNumber = currentFloorNumber;
                    lowestSpotNumber = currentSpotNumber;
                }
            }
        }
        
        return nearestSpot;
    }
}
