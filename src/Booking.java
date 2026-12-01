public class Booking {
    private int bookingId;
    private Customer customer;
    private Room room;
    private int numberOfDays;
    private double totalCost;
    private boolean active;

    public Booking(int bookingId, Customer customer, Room room, int numberOfDays) {
        this.bookingId = bookingId;
        this.customer = customer;
        this.room = room;
        this.numberOfDays = numberOfDays;
        this.totalCost = room.getPricePerNight() * numberOfDays;
        this.active = true;
    }

    public int getBookingId() {
        return bookingId;
    }

    public boolean isActive() {
        return active;
    }

    public Room getRoom() {
        return room;
    }

    public void cancel() {
        active = false;
        room.setAvailable(true);
    }

    public void displayBooking() {
        System.out.println("----------------------------------------");
        System.out.println("Booking ID   : " + bookingId);
        System.out.println("Customer     : " + customer.getName());
        System.out.println("Phone        : " + customer.getPhone());
        System.out.println("Room Number  : " + room.getRoomNumber());
        System.out.println("Room Type    : " + room.getRoomType());
        System.out.println("Days         : " + numberOfDays);
        System.out.printf("Price/Night  : Rs. %.2f%n", room.getPricePerNight());
        System.out.printf("Total Cost   : Rs. %.2f%n", totalCost);
        System.out.println("Status       : " + (active ? "Active" : "Cancelled"));
        System.out.println("----------------------------------------");
    }
}
