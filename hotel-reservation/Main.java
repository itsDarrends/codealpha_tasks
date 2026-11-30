
import java.util.List;
import java.util.Scanner;

public class Main {

    private static final String DATA_FILE = "reservations.txt";

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        HotelReservationSystem system = new HotelReservationSystem(new ReservationStorage(DATA_FILE));

        int choice;
        do {
            System.out.println("\n=== HOTEL RESERVATION SYSTEM ===");
            System.out.println("1. Search available rooms");
            System.out.println("2. Book a room");
            System.out.println("3. View reservations");
            System.out.println("4. Cancel reservation");
            System.out.println("5. Exit");
            choice = readInt(scanner, "Choose: ");

            switch (choice) {
                case 1 ->
                    showAvailableRooms(system);
                case 2 ->
                    bookRoom(scanner, system);
                case 3 ->
                    showReservations(system);
                case 4 ->
                    cancelReservation(scanner, system);
                case 5 -> {
                    system.save();
                    System.out.println("Data saved. Goodbye!");
                }
                default ->
                    System.out.println("Choose a number from 1 to 5.");
            }
        } while (choice != 5);

        scanner.close();
    }

    private static void showAvailableRooms(HotelReservationSystem system) {
        List<Room> available = system.getAvailableRooms();
        System.out.println("\nAVAILABLE ROOMS");
        if (available.isEmpty()) {
            System.out.println("No rooms are currently available.");
            return;
        }
        for (Room r : available) {
            System.out.printf("Room %d | %-8s | Rs %.2f per night%n",
                    r.getNumber(), r.getCategory(), r.getPricePerNight());
        }
    }

    private static void bookRoom(Scanner scanner, HotelReservationSystem system) {
        showAvailableRooms(system);
        int number = readInt(scanner, "Enter room number to book: ");
        Room room = system.findRoom(number);
        if (room == null || room.isBooked()) {
            System.out.println("That room does not exist or is unavailable.");
            return;
        }

        System.out.print("Guest name: ");
        String guest = scanner.nextLine().trim();
        if (guest.isEmpty()) {
            System.out.println("Guest name cannot be empty.");
            return;
        }

        int nights = readInt(scanner, "Number of nights: ");
        if (nights <= 0) {
            System.out.println("Number of nights must be positive.");
            return;
        }

        double total = room.getPricePerNight() * nights;
        System.out.printf("Total payment: Rs %.2f%n", total);
        System.out.print("Simulate payment? (yes/no): ");
        String payment = scanner.nextLine().trim();
        if (!payment.equalsIgnoreCase("yes")) {
            System.out.println("Booking cancelled; no payment was made.");
            return;
        }

        if (system.createReservation(guest, number, nights)) {
            System.out.println("Payment successful (simulation). Reservation confirmed.");
        } else {
            System.out.println("Could not complete reservation.");
        }
    }

    private static void showReservations(HotelReservationSystem system) {
        List<Reservation> reservations = system.getReservations();
        if (reservations.isEmpty()) {
            System.out.println("No reservations found.");
            return;
        }
        System.out.println("\nCURRENT RESERVATIONS");
        for (Reservation r : reservations) {
            System.out.println(r);
        }
    }

    private static void cancelReservation(Scanner scanner, HotelReservationSystem system) {
        List<Reservation> reservations = system.getReservations();
        if (reservations.isEmpty()) {
            System.out.println("There are no reservations to cancel.");
            return;
        }
        showReservations(system);
        int number = readInt(scanner, "Enter room number for the reservation to cancel: ");
        if (system.cancelReservation(number)) {
            System.out.println("Reservation cancelled and room made available.");
        } else {
            System.out.println("Reservation not found.");
        }
    }

    private static int readInt(Scanner scanner, String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                return Integer.parseInt(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Enter a whole number.");
            }
        }
    }
}
