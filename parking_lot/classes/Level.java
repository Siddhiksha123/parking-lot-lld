package parking_lot.classes;

import java.util.List;
import java.util.UUID;

public class Level {
    private String levelId;
    private List<ParkingSpot> parkingSpots;

    public Level( List<ParkingSpot> parkingSpots) {
        this.levelId = UUID.randomUUID().toString(); // Generate a unique level ID
        this.parkingSpots = parkingSpots;
    }

    public void setLevelId(String levelId) {
        this.levelId = levelId;
    }

    public void setParkingSpots(List<ParkingSpot> parkingSpots) {
        this.parkingSpots = parkingSpots;
    }

    public String getLevelId() {
        return levelId;
    }

    public List<ParkingSpot> getParkingSpots() {
        return parkingSpots;
    }
}
