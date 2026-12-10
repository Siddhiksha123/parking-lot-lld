package parking_lot.classes;
import java.util.UUID;

import parking_lot.constant.VehicleType;

public class ParkingSpot {
    private String spotId;
    private VehicleType supportedVehicleType;
    private Vehicle parkedVehicle;

    public ParkingSpot( VehicleType supportedVehicleType) {
        this.spotId = UUID.randomUUID().toString(); // Generate a unique spot ID
        this.supportedVehicleType = supportedVehicleType;
        this.parkedVehicle = null;
    }

    // Getters and Setters
    public String getSpotId() {
        return spotId;
    }

    public VehicleType getSupportedVehicleType() {
        return supportedVehicleType;
    }

    public Vehicle getParkedVehicle() {
        return parkedVehicle;
    }

    public void setSpotId(String spotId) {
        this.spotId = spotId;
    }

    public void setSupportedVehicleType(VehicleType supportedVehicleType) {
        this.supportedVehicleType = supportedVehicleType;
    }

    public void setParkedVehicle(Vehicle parkedVehicle) {
        this.parkedVehicle = parkedVehicle;
    }


}
