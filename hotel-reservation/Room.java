public class Room {
    private final int number;
    private final String category;
    private final double pricePerNight;
    private boolean booked;

    public Room(int number, String category, double pricePerNight) {
        this.number = number;
        this.category = category;
        this.pricePerNight = pricePerNight;
        this.booked = false;
    }

    public int getNumber() {
        return number;
    }

    public String getCategory() {
        return category;
    }

    public double getPricePerNight() {
        return pricePerNight;
    }

    public boolean isBooked() {
        return booked;
    }

    public void setBooked(boolean booked) {
        this.booked = booked;
    }
}