package parkingLotJava.src.models;

import java.util.List;

public class ParkingLot {
    private int id;
    private String name;
    private int totalFloors;
    private List<Floor> floors;

    public ParkingLot(int id, String name, int totalFloors, List<Floor> floors) {
        this.id = id;
        this.name = name;
        this.totalFloors = totalFloors;
        this.floors = floors;
    }

    public List<Floor> getFloors() {
        return floors;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public int getTotalFloors() {
        return totalFloors;
    }
}