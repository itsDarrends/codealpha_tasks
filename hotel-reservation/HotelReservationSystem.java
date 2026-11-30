
import java.util.ArrayList;
import java.util.List;

public class HotelReservationSystem {

    private final List<Room> rooms = new ArrayList<>();
    private final List<Reservation> reservations = new ArrayList<>();
    private final ReservationStorage storage;

    public HotelReservationSystem(ReservationStorage storage) {
        this.storage = storage;
        seedDefaultRooms();
        this.reservations.addAll(storage.load(rooms));
    }

    private void seedDefaultRooms() {
        rooms.add(new Room(101, "Standard", 50000));
        rooms.add(new Room(102, "Standard", 50000));
        rooms.add(new Room(201, "Deluxe", 85000));
        rooms.add(new Room(202, "Deluxe", 85000));
        rooms.add(new Room(301, "Suite", 130000));
    }

    public List<Room> getAvailableRooms() {
        List<Room> available = new ArrayList<>();
        for (Room r : rooms) {
            if (!r.isBooked()) {
                available.add(r);
            }
        }
        return available;
    }

    public Room findRoom(int number) {
        for (Room r : rooms) {
            if (r.getNumber() == number) {
                return r;
            }
        }
        return null;
    }

    public boolean createReservation(String guestName, int roomNumber, int nights) {
        Room room = findRoom(roomNumber);
        if (room == null || room.isBooked() || guestName == null || guestName.isBlank() || nights <= 0) {
            return false;
        }
        double total = room.getPricePerNight() * nights;
        room.setBooked(true);
        reservations.add(new Reservation(guestName.trim(), roomNumber, nights, total));
        storage.save(reservations);
        return true;
    }

    public List<Reservation> getReservations() {
        return List.copyOf(reservations);
    }

    public boolean cancelReservation(int roomNumber) {
        Reservation target = null;
        for (Reservation r : reservations) {
            if (r.getRoomNumber() == roomNumber) {
                target = r;
                break;
            }
        }
        if (target == null) {
            return false;
        }
        reservations.remove(target);
        Room room = findRoom(roomNumber);
        if (room != null) {
            room.setBooked(false);
        }
        storage.save(reservations);
        return true;
    }

    public void save() {
        storage.save(reservations);
    }
}
