package parking_lot.classes;
import parking_lot.constant.VehicleType;

public class ParkingSpot {
    private int spotId;
    private VehicleType supportedVehicleType;
    private Vehicle parkedVehicle;

    public ParkingSpot(int spotId, VehicleType supportedVehicleType) {
        this.spotId = spotId;
        this.supportedVehicleType = supportedVehicleType;
        this.parkedVehicle = null;
    }

    // Getters and Setters
    public int getSpotId() {
        return spotId;
    }

    public VehicleType getSupportedVehicleType() {
        return supportedVehicleType;
    }

    public Vehicle getParkedVehicle() {
        return parkedVehicle;
    }

    public void setSpotId(int spotId) {
        this.spotId = spotId;
    }

    public void setSupportedVehicleType(VehicleType supportedVehicleType) {
        this.supportedVehicleType = supportedVehicleType;
    }

    public void setParkedVehicle(Vehicle parkedVehicle) {
        this.parkedVehicle = parkedVehicle;
    }


}
