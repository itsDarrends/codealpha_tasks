public class Reservation {
    private final String guestName;
    private final int roomNumber;
    private final int nights;
    private final double total;

    public Reservation(String guestName, int roomNumber, int nights, double total) {
        this.guestName = guestName;
        this.roomNumber = roomNumber;
        this.nights = nights;
        this.total = total;
    }

    public String getGuestName() {
        return guestName;
    }

    public int getRoomNumber() {
        return roomNumber;
    }

    public int getNights() {
        return nights;
    }

    public double getTotal() {
        return total;
    }

    @Override
    public String toString() {
        return guestName + " | Room " + roomNumber + " | " + nights
                + " night(s) | Total: Rs " + String.format("%.2f", total);
    }
}