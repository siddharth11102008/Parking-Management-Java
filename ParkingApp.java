import java.util.Scanner;

public class ParkingApp {

    public static void main(String[] args) {

        try (Scanner sc = new Scanner(System.in)) {
            ParkingService service = new ParkingService();
            int choice = -1;
            
            do {
                System.out.println("\n===== PARKING SYSTEM =====");
                System.out.println("1. Add Vehicle");
                System.out.println("2. View Vehicles");
                System.out.println("3. Update Vehicle");
                System.out.println("4. Delete Vehicle");
                System.out.println("5. Check-In");
                System.out.println("6. Check-Out");
                System.out.println("7. Report");
                System.out.println("8. Slot Report");
                System.out.println("0. Exit");
                System.out.print("Choice: ");
                
                if (!sc.hasNextInt()) {
                    System.out.println("Invalid input!");
                    sc.next();
                    continue;
                }
                
                choice = sc.nextInt();
                sc.nextLine();
                
                switch (choice) {
                    case 1 -> service.addVehicle(sc);
                    case 2 -> service.viewVehicles();
                    case 3 -> service.updateVehicle(sc);
                    case 4 -> service.deleteVehicle(sc);
                    case 5 -> service.checkInVehicle(sc);
                    case 6 -> service.checkOutVehicle(sc);
                    case 7 -> service.vehicleReport();
                    case 8 -> service.slotReport();
                    case 0 -> System.out.println("Exit");
                    default -> System.out.println("Invalid!");
                }
                
            } while (choice != 0);
        }
    }
}