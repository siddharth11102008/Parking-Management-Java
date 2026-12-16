import java.io.*;
import java.util.*;

public class FileService {

    private static final String DB_FILE = "parking_db.txt";
    private static final String DISPLAY_FILE = "data.txt";

    public static List<Vehicle> loadVehicles() {
        List<Vehicle> list = new ArrayList<>();

        try (BufferedReader br = new BufferedReader(new FileReader(DB_FILE))) {
            String line;

            while ((line = br.readLine()) != null) {

                String[] data = line.split("\t");

                if (data.length == 8) {
                    list.add(new Vehicle(
                            data[0],
                            data[1],
                            data[2],
                            data[3],
                            data[4],
                            data[5],
                            data[6],
                            Integer.parseInt(data[7])
                    ));
                }
            }

        } catch (IOException e) {
            // file not found first time
        }

        return list;
    }

    public static void saveVehicles(List<Vehicle> list) {

        saveRawData(list);
        saveFormattedData(list);
    }

    // Raw database file
    private static void saveRawData(List<Vehicle> list) {

        try (PrintWriter pw = new PrintWriter(new FileWriter(DB_FILE))) {

            for (Vehicle v : list) {
                pw.println(v.toFileString());
            }

        } catch (IOException e) {
            System.out.println("Error saving raw data.");
        }
    }

    // Pretty formatted file
    private static void saveFormattedData(List<Vehicle> list) {

        try (PrintWriter pw = new PrintWriter(new FileWriter(DISPLAY_FILE))) {

            pw.printf("%-15s %-15s %-10s %-20s %-20s %-20s %-20s %-5s%n",
                    "Plate", "Owner", "Type", "Created", "Updated",
                    "CheckIn", "CheckOut", "Slot");

            pw.println("------------------------------------------------------------------------------------------------------------------");

            for (Vehicle v : list) {

                String slot = (v.getSlotNumber() == -1)
                        ? "-1"
                        : String.valueOf(v.getSlotNumber());

                pw.printf("%-15s %-15s %-10s %-20s %-20s %-20s %-20s %-5s%n",
                        v.getPlateNumber(),
                        v.getOwnerName(),
                        v.getVehicleType(),
                        v.getCreatedTime(),
                        v.getUpdatedTime(),
                        v.getCheckInTime(),
                        v.getCheckOutTime(),
                        slot);
            }

        } catch (IOException e) {
            System.out.println("Error saving display file.");
        }
    }
}