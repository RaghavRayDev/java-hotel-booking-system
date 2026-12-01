public abstract class Room {
    private int roomNumber;
    private boolean available;

    public Room(int roomNumber) {
        this.roomNumber = roomNumber;
        this.available = true;
    }

    public int getRoomNumber() {
        return roomNumber;
    }

    public boolean isAvailable() {
        return available;
    }

    public void setAvailable(boolean available) {
        this.available = available;
    }

    public abstract String getRoomType();
    public abstract double getPricePerNight();

    public void displayRoom() {
        System.out.printf("%-10d %-12s Rs. %-10.2f %-10s%n",
                roomNumber, getRoomType(), getPricePerNight(),
                available ? "Available" : "Booked");
    }
}
