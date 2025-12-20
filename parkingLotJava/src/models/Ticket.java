package parkingLotJava.src.models;

import java.time.Instant;
import java.util.UUID;

public class Ticket {
    private String ticketNumber;
    private Vehicle vehicle;
    private ParkingSpot parkingSpot;
    private Instant issueTime;

    public Ticket(Vehicle vehicle, ParkingSpot parkingSpot) {
        this.ticketNumber = UUID.randomUUID().toString();
        this.vehicle = vehicle;
        this.parkingSpot = parkingSpot;
        this.issueTime = Instant.now();
    }

    public String getTicketNumber() {
        return ticketNumber;
    }

    public Vehicle getVehicle() {
        return vehicle;
    }

    public ParkingSpot getParkingSpot() {
        return parkingSpot;
    }

    public Instant getIssueTime() {
        return issueTime;
    }

    // Calculate parking duration in seconds
    public long getParkingDuration() {
        return Instant.now().getEpochSecond() - issueTime.getEpochSecond();
    }
}
