import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Vehicle {

    final private String plateNumber;
    private String ownerName;
    private String vehicleType;

    final private String createdTime;
    private String updatedTime;
    private String checkInTime;
    private String checkOutTime;

    private int slotNumber;

    private static final DateTimeFormatter formatter =
        DateTimeFormatter.ofPattern("HH-mm  dd-MM-yy");

    public Vehicle(String plateNumber, String ownerName, String vehicleType) {
        this.plateNumber = plateNumber;
        this.ownerName = ownerName;
        this.vehicleType = vehicleType;
        this.createdTime = LocalDateTime.now().format(formatter);
        this.updatedTime = "-";
        this.checkInTime = "-";
        this.checkOutTime = "-";
        this.slotNumber = -1;
    }

    public Vehicle(String plateNumber, String ownerName, String vehicleType,
                   String createdTime, String updatedTime,
                   String checkInTime, String checkOutTime, int slotNumber) {

        this.plateNumber = plateNumber;
        this.ownerName = ownerName;
        this.vehicleType = vehicleType;
        this.createdTime = createdTime;
        this.updatedTime = updatedTime;
        this.checkInTime = checkInTime;
        this.checkOutTime = checkOutTime;
        this.slotNumber = slotNumber;
    }

    public String getPlateNumber() { return plateNumber; }
    public String getOwnerName() { return ownerName; }
    public String getVehicleType() { return vehicleType; }
    public String getCreatedTime() { return createdTime; }
    public String getUpdatedTime() { return updatedTime; }
    public String getCheckInTime() { return checkInTime; }
    public String getCheckOutTime() { return checkOutTime; }
    public int getSlotNumber() { return slotNumber; }

    public void setOwnerName(String ownerName) {
        this.ownerName = ownerName;
        this.updatedTime = LocalDateTime.now().format(formatter);
    }

    public void setVehicleType(String vehicleType) {
        this.vehicleType = vehicleType;
        this.updatedTime = LocalDateTime.now().format(formatter);
    }

    public void setCheckInTime() {
        this.checkInTime = LocalDateTime.now().format(formatter);
    }

    public void setCheckOutTime() {
        this.checkOutTime = LocalDateTime.now().format(formatter);
    }

    public void setSlotNumber(int slotNumber) {
        this.slotNumber = slotNumber;
    }

    public String toFileString() {
        return plateNumber + "\t" + ownerName + "\t" + vehicleType + "\t" +
               createdTime + "\t" + updatedTime + "\t" +
               checkInTime + "\t" + checkOutTime + "\t" + slotNumber;
    }
}