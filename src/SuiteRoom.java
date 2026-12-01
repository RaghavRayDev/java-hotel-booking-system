public class SuiteRoom extends Room {
    public SuiteRoom(int roomNumber) {
        super(roomNumber);
    }

    @Override
    public String getRoomType() {
        return "Suite";
    }

    @Override
    public double getPricePerNight() {
        return 4000.0;
    }
}
