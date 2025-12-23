package parkingLotJava.src.services;

import parkingLotJava.src.models.Floor;
import parkingLotJava.src.models.ParkingSpot;
import parkingLotJava.src.models.Vehicle;

/**
 * Service class for Floor-level business logic
 * Separates business operations from the Floor data model
 */
public class FloorService {
    
    /**
     * Find first available spot on a floor for the given vehicle
     * 
     * @param floor The floor to search
     * @param vehicle Vehicle to be parked
     * @return Available ParkingSpot or null if none found
     */
    public ParkingSpot findAvailableSpot(Floor floor, Vehicle vehicle) {
        for (ParkingSpot parkingSpot : floor.getParkingSpots()) {
            if (parkingSpot.isAvailable() && parkingSpot.canFitVehicle(vehicle)) {
                return parkingSpot;
            }
        }
        return null;
    }
    
    /**
     * Find the nearest available spot (lowest spot number) on a floor
     * 
     * @param floor The floor to search
     * @param vehicle Vehicle to be parked
     * @return Nearest available ParkingSpot or null if none found
     */
    public ParkingSpot findNearestAvailableSpot(Floor floor, Vehicle vehicle) {
        ParkingSpot nearestSpot = null;
        int lowestSpotNumber = Integer.MAX_VALUE;
        
        for (ParkingSpot parkingSpot : floor.getParkingSpots()) {
            if (parkingSpot.isAvailable() && parkingSpot.canFitVehicle(vehicle)) {
                if (parkingSpot.getSpotNumber() < lowestSpotNumber) {
                    nearestSpot = parkingSpot;
                    lowestSpotNumber = parkingSpot.getSpotNumber();
                }
            }
        }
        
        return nearestSpot;
    }
    
    /**
     * Count available spots on a floor for a specific vehicle type
     * 
     * @param floor The floor to check
     * @param vehicle Vehicle to check compatibility
     * @return Number of available spots
     */
    public int countAvailableSpots(Floor floor, Vehicle vehicle) {
        int count = 0;
        for (ParkingSpot parkingSpot : floor.getParkingSpots()) {
            if (parkingSpot.isAvailable() && parkingSpot.canFitVehicle(vehicle)) {
                count++;
            }
        }
        return count;
    }
}
