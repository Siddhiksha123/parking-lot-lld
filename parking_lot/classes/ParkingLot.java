package parking_lot.classes;

import java.util.*;

public class ParkingLot
{
   private String parkingLotId;
   private String parkingLotName;
   private List<Level> levels;

   public ParkingLot(String parkingLotId, String parkingName, List<Level> levels, String parkingLotName) {
      this.parkingLotId = parkingLotId;
      this.parkingLotName = parkingLotName;
      this.levels = levels;
   }
   
   public String getParkingLotId() {
    return parkingLotId;
   }
   public String getParkingLotName() {
    return parkingLotName;
   }
   public List<Level> getLevels() {
    return levels;
   }
   public void setParkingLotId(String parkingLotId) { 
      this.parkingLotId = parkingLotId;
   }
   public void setParkingLotName(String parkingLotName) {
      this.parkingLotName = parkingLotName;
   }
   public void setLevels(List<Level> levels) {
      this.levels = levels;
   }
   

}