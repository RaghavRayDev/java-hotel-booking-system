import java.util.ArrayList;

public class Hotel {
    private ArrayList<Room> rooms;
    private ArrayList<Booking> bookings;
    private int nextBookingId;

    public Hotel() {
        rooms = new ArrayList<>();
        bookings = new ArrayList<>();
        nextBookingId = 1001;

        // Sample rooms of four different types
        rooms.add(new SingleRoom(101));
        rooms.add(new SingleRoom(102));
        rooms.add(new DoubleRoom(201));
        rooms.add(new DoubleRoom(202));
        rooms.add(new DeluxeRoom(301));
        rooms.add(new DeluxeRoom(302));
        rooms.add(new SuiteRoom(401));
        rooms.add(new SuiteRoom(402));
    }

    public void showAvailableRooms() {
        System.out.println("\\n============== AVAILABLE ROOMS ==============");
        System.out.printf("%-10s %-12s %-16s %-10s%n",
                "Room No.", "Room Type", "Price/Night", "Status");
        boolean found = false;

        for (Room room : rooms) {
            if (room.isAvailable()) {
                room.displayRoom();
                found = true;
            }
        }

        if (!found) {
            System.out.println("No rooms are currently available.");
        }
    }

    public void showAllRooms() {
        System.out.println("\\n================ ALL ROOMS =================");
        System.out.printf("%-10s %-12s %-16s %-10s%n",
                "Room No.", "Room Type", "Price/Night", "Status");
        for (Room room : rooms) {
            room.displayRoom();
        }
    }

    public void bookRoom(String customerName, String phone, int roomNumber, int days) {
        if (customerName.trim().isEmpty() || phone.trim().isEmpty()) {
            System.out.println("Name and phone number cannot be empty.");
            return;
        }
        if (days <= 0) {
            System.out.println("Number of days must be greater than zero.");
            return;
        }

        Room selectedRoom = findRoom(roomNumber);
        if (selectedRoom == null) {
            System.out.println("Invalid room number.");
            return;
        }
        if (!selectedRoom.isAvailable()) {
            System.out.println("Sorry, this room is already booked.");
            return;
        }

        Customer customer = new Customer(customerName, phone);
        Booking booking = new Booking(nextBookingId++, customer, selectedRoom, days);
        selectedRoom.setAvailable(false);
        bookings.add(booking);

        System.out.println("\\nRoom booked successfully!");
        booking.displayBooking();
    }

    public void cancelBooking(int bookingId) {
        Booking booking = findBooking(bookingId);
        if (booking == null) {
            System.out.println("Booking ID not found.");
        } else if (!booking.isActive()) {
            System.out.println("This booking has already been cancelled.");
        } else {
            booking.cancel();
            System.out.println("Booking cancelled successfully. Room "
                    + booking.getRoom().getRoomNumber() + " is now available.");
        }
    }

    public void showBookingDetails(int bookingId) {
        Booking booking = findBooking(bookingId);
        if (booking == null) {
            System.out.println("Booking ID not found.");
        } else {
            booking.displayBooking();
        }
    }

    public void showAllBookings() {
        System.out.println("\\n============== BOOKING RECORDS ==============");
        if (bookings.isEmpty()) {
            System.out.println("No bookings have been made yet.");
            return;
        }
        for (Booking booking : bookings) {
            booking.displayBooking();
        }
    }

    private Room findRoom(int roomNumber) {
        for (Room room : rooms) {
            if (room.getRoomNumber() == roomNumber) {
                return room;
            }
        }
        return null;
    }

    private Booking findBooking(int bookingId) {
        for (Booking booking : bookings) {
            if (booking.getBookingId() == bookingId) {
                return booking;
            }
        }
        return null;
    }
}
