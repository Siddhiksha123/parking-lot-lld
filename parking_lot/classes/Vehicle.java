package parking_lot.classes;

import java.util.UUID;

import parking_lot.constant.VehicleType;


public class Vehicle {
private String vehicleId;
private String vehicleNumber;
private VehicleType vehicleType;


public Vehicle(String vehicleId , VehicleType vehicleType, String vehicleNumber) {
    this.vehicleId = UUID.randomUUID().toString();
    this.vehicleType = vehicleType;
    this.vehicleNumber = vehicleNumber;
}
public String getVehicleId()
{
    return vehicleId;
}

public VehicleType getVehicleType() {
    return vehicleType;
}
public void setVehicleType(VehicleType vehicleType) {
    this.vehicleType = vehicleType;
}
public String getVehicleNumber() {
    return vehicleNumber;
}
public void setVehicleNumber(String vehicleNumber) {
    this.vehicleNumber = vehicleNumber;
}


}
