
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.List;

public class ReservationStorage {

    private final String filePath;

    public ReservationStorage(String filePath) {
        this.filePath = filePath;
    }

    public void save(List<Reservation> reservations) {
        try (PrintWriter out = new PrintWriter(new FileWriter(filePath))) {
            for (Reservation r : reservations) {
                String safeGuest = r.getGuestName().replace("|", "");
                out.println(r.getRoomNumber() + "|" + r.getNights() + "|" + r.getTotal() + "|" + safeGuest);
            }
        } catch (IOException e) {
            System.out.println("Could not save reservations: " + e.getMessage());
        }
    }

    public List<Reservation> load(List<Room> rooms) {
        List<Reservation> loaded = new ArrayList<>();
        File file = new File(filePath);
        if (!file.exists()) {
            return loaded;
        }

        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split("\\|", 4);
                if (parts.length != 4) {
                    continue;
                }
                int roomNumber = Integer.parseInt(parts[0]);
                int nights = Integer.parseInt(parts[1]);
                double total = Double.parseDouble(parts[2]);

                Room room = findRoom(rooms, roomNumber);
                if (room != null && !room.isBooked()) {
                    room.setBooked(true);
                    loaded.add(new Reservation(parts[3], roomNumber, nights, total));
                }
            }
        } catch (IOException | NumberFormatException e) {
            System.out.println("Could not load saved reservations: " + e.getMessage());
        }
        return loaded;
    }

    private Room findRoom(List<Room> rooms, int number) {
        for (Room r : rooms) {
            if (r.getNumber() == number) {
                return r;
            }
        }
        return null;
    }
}
