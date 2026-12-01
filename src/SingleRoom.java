public class SingleRoom extends Room {
    public SingleRoom(int roomNumber) {
        super(roomNumber);
    }

    @Override
    public String getRoomType() {
        return "Single";
    }

    @Override
    public double getPricePerNight() {
        return 1000.0;
    }
}
