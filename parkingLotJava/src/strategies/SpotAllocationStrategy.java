package parkingLotJava.src.strategies;

import parkingLotJava.src.models.Floor;
import parkingLotJava.src.models.ParkingSpot;
import parkingLotJava.src.models.Vehicle;

import java.util.List;

/**
 * Strategy interface for parking spot allocation algorithms
 * Allows different strategies to be plugged in at runtime
 */
public interface SpotAllocationStrategy {
    
    /**
     * Find an available parking spot for the given vehicle
     * 
     * @param floors List of floors in the parking lot
     * @param vehicle Vehicle to be parked
     * @return Available ParkingSpot or null if none found
     */
    ParkingSpot findAvailableSpot(List<Floor> floors, Vehicle vehicle);
}
