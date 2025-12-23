package parkingLotJava.src.models;

import parkingLotJava.src.enums.VehicleType;

import java.util.Objects;

public class ParkingSpot {
    private int spotNumber;
    private VehicleType vehicleType;
    private boolean isAvailable;
    private Vehicle vehicle;

    public ParkingSpot(int spotNumber, VehicleType vehicleType, boolean isAvailable, Vehicle vehicle) {
        this.spotNumber = spotNumber;
        this.vehicleType = vehicleType;
        this.isAvailable = isAvailable;
        this.vehicle = vehicle;
    }

    public boolean isAvailable() {
        return isAvailable;
    }

    public boolean canFitVehicle(Vehicle vehicle) {
        return vehicle.getVehicleType() == this.vehicleType;
    }

    public void assignVehicle(Vehicle vehicle) {
        this.vehicle = vehicle;
        this.isAvailable = false;
    }

    public void unassignVehicle() {
        this.vehicle = null;
        this.isAvailable = true;
    }

    public int getSpotNumber() {
        return spotNumber;
    }

    public VehicleType getVehicleType() {
        return vehicleType;
    }

    public Vehicle getVehicle() {
        return vehicle;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        ParkingSpot that = (ParkingSpot) o;
        return spotNumber == that.spotNumber;
    }

    @Override
    public int hashCode() {
        return Objects.hash(spotNumber);
    }
}
