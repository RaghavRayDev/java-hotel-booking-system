public class DeluxeRoom extends Room {
    public DeluxeRoom(int roomNumber) {
        super(roomNumber);
    }

    @Override
    public String getRoomType() {
        return "Deluxe";
    }

    @Override
    public double getPricePerNight() {
        return 2500.0;
    }
}
