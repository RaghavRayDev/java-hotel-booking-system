public class DoubleRoom extends Room {
    public DoubleRoom(int roomNumber) {
        super(roomNumber);
    }

    @Override
    public String getRoomType() {
        return "Double";
    }

    @Override
    public double getPricePerNight() {
        return 1800.0;
    }
}
