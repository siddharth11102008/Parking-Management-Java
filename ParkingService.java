import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.*;

public class ParkingService {

    private final List<Vehicle> vehicles;
    private final int TOTAL_SLOTS = 5;

    private static final DateTimeFormatter formatter =
            DateTimeFormatter.ofPattern("HH-mm  dd-MM-yy");

    public ParkingService() {
        vehicles = FileService.loadVehicles();
    }

    // Find vehicle by plate
    private Vehicle findVehicle(String plate) {
        for (Vehicle v : vehicles) {
            if (v.getPlateNumber().equalsIgnoreCase(plate)) {
                return v;
            }
        }
        return null;
    }

    // Validate name/type
    private boolean isValidName(String input) {
        return input.matches("[a-zA-Z ]+");
    }

    // Get free slot
    private int getFreeSlot() {
        boolean[] slots = new boolean[TOTAL_SLOTS + 1];

        for (Vehicle v : vehicles) {
            if (v.getSlotNumber() > 0 && v.getCheckOutTime().equals("-")) {
                slots[v.getSlotNumber()] = true;
            }
        }

        for (int i = 1; i <= TOTAL_SLOTS; i++) {
            if (!slots[i]) {
                return i;
            }
        }
        return -1;
    }

    // Add vehicle
    public void addVehicle(Scanner sc) {

        System.out.print("Enter Plate Number: ");
        String plate = sc.nextLine();

        if (findVehicle(plate) != null) {
            System.out.println("Vehicle already exists!");
            return;
        }

        System.out.print("Enter Owner Name: ");
        String owner = sc.nextLine();

        if (!isValidName(owner)) {
            System.out.println("Invalid owner name!");
            return;
        }

        System.out.print("Enter Vehicle Type: ");
        String type = sc.nextLine();

        if (!isValidName(type)) {
            System.out.println("Invalid vehicle type!");
            return;
        }

        Vehicle v = new Vehicle(plate, owner, type);
        vehicles.add(v);
        FileService.saveVehicles(vehicles);

        System.out.println("Vehicle Added Successfully!");
        System.out.println("Created Time: " + v.getCreatedTime());
    }

    // View all vehicles
    public void viewVehicles() {

        if (vehicles.isEmpty()) {
            System.out.println("No vehicles found!");
            return;
        }

        System.out.printf("%-15s %-15s %-10s %-18s %-18s %-18s %-18s %-12s%n",
                "Plate", "Owner", "Type", "Created", "Updated",
                "CheckIn", "CheckOut", "Slot");

        System.out.println("---------------------------------------------------------------------------------------------------------------------------");

        for (Vehicle v : vehicles) {

            String slot = (v.getSlotNumber() == -1)
                    ? "Not Parked"
                    : "S-" + v.getSlotNumber();

            System.out.printf("%-15s %-15s %-10s %-18s %-18s %-18s %-18s %-12s%n",
                    v.getPlateNumber(),
                    
                    v.getOwnerName(),
                    v.getVehicleType(),
                    v.getCreatedTime(),
                    v.getUpdatedTime(),
                    v.getCheckInTime(),
                    v.getCheckOutTime(),
                    slot);
        }
    }

    // Update vehicle
    public void updateVehicle(Scanner sc) {

        viewVehicles();

        System.out.print("\nEnter Plate Number to Update: ");
        String plate = sc.nextLine();

        Vehicle v = findVehicle(plate);

        if (v == null) {
            System.out.println("Vehicle not found!");
            return;
        }

        System.out.print("Enter New Owner Name: ");
        String owner = sc.nextLine();

        if (!isValidName(owner)) {
            System.out.println("Invalid owner name!");
            return;
        }

        System.out.print("Enter New Vehicle Type: ");
        String type = sc.nextLine();

        if (!isValidName(type)) {
            System.out.println("Invalid vehicle type!");
            return;
        }

        v.setOwnerName(owner);
        v.setVehicleType(type);

        FileService.saveVehicles(vehicles);

        System.out.println("Vehicle Updated Successfully!");
        System.out.println("Updated Time: " + v.getUpdatedTime());
    }

    // Delete vehicle
    public void deleteVehicle(Scanner sc) {

        viewVehicles();

        System.out.print("\nEnter Plate Number to Delete: ");
        String plate = sc.nextLine();

        Vehicle v = findVehicle(plate);

        if (v == null) {
            System.out.println("Vehicle not found!");
            return;
        }

        vehicles.remove(v);
        FileService.saveVehicles(vehicles);

        System.out.println("Vehicle Deleted Successfully!");
        System.out.println("Deleted Time: " + LocalDateTime.now().format(formatter));
    }

    // Check-in
    public void checkInVehicle(Scanner sc) {

        viewVehicles();

        System.out.print("\nEnter Plate Number to Check-In: ");
        String plate = sc.nextLine();

        Vehicle v = findVehicle(plate);

        if (v == null) {
            System.out.println("Vehicle not found!");
            return;
        }

        if (v.getSlotNumber() != -1) {
            System.out.println("Vehicle already checked-in!");
            return;
        }

        int slot = getFreeSlot();

        if (slot == -1) {
            System.out.println("Parking Full!");
            return;
        }

        v.setSlotNumber(slot);
        v.setCheckInTime();

        FileService.saveVehicles(vehicles);

        System.out.println("Vehicle Checked-In Successfully!");
        System.out.println("Allocated Slot: S-" + slot);
        System.out.println("Check-In Time: " + v.getCheckInTime());
    }

    // Check-out
    public void checkOutVehicle(Scanner sc) {

        viewVehicles();

        System.out.print("\nEnter Plate Number to Check-Out: ");
        String plate = sc.nextLine();

        Vehicle v = findVehicle(plate);

        if (v == null) {
            System.out.println("Vehicle not found!");
            return;
        }

        if (v.getSlotNumber() == -1) {
            System.out.println("Vehicle is not parked!");
            return;
        }

        int oldSlot = v.getSlotNumber();

        v.setCheckOutTime();
        v.setSlotNumber(-1);

        FileService.saveVehicles(vehicles);

        System.out.println("Vehicle Checked-Out Successfully!");
        System.out.println("Freed Slot: S-" + oldSlot);
        System.out.println("Check-Out Time: " + v.getCheckOutTime());
    }

    // Vehicle report
    public void vehicleReport() {
        System.out.println("\n===== VEHICLE REPORT =====");
        System.out.println("Total Vehicles: " + vehicles.size());

        int parked = 0;

        for (Vehicle v : vehicles) {
            if (v.getSlotNumber() != -1) {
                parked++;
            }
        }

        System.out.println("Currently Parked: " + parked);
        System.out.println("Not Parked: " + (vehicles.size() - parked));
    }

    // Slot report
    public void slotReport() {

        int reserved = 0;

        for (Vehicle v : vehicles) {
            if (v.getSlotNumber() != -1) {
                reserved++;
            }
        }

        int free = TOTAL_SLOTS - reserved;

        System.out.println("\n===== SLOT REPORT =====");
        System.out.println("Total Slots   : " + TOTAL_SLOTS);
        System.out.println("Reserved Slots: " + reserved);
        System.out.println("Free Slots    : " + free);
    }
}   