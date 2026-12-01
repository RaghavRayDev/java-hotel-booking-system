import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Hotel hotel = new Hotel();
        int choice;

        do {
            System.out.println("\\n============================================");
            System.out.println("       HOTEL ROOM BOOKING SYSTEM");
            System.out.println("============================================");
            System.out.println("1. View Available Rooms");
            System.out.println("2. Book a Room");
            System.out.println("3. Cancel a Booking");
            System.out.println("4. Display Booking Details");
            System.out.println("5. View All Rooms");
            System.out.println("6. View All Bookings");
            System.out.println("0. Exit");
            System.out.print("Enter your choice: ");

            while (!sc.hasNextInt()) {
                System.out.print("Please enter a valid number: ");
                sc.next();
            }
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    hotel.showAvailableRooms();
                    break;

                case 2:
                    System.out.print("Enter customer name: ");
                    String name = sc.nextLine();
                    System.out.print("Enter phone number: ");
                    String phone = sc.nextLine();

                    hotel.showAvailableRooms();
                    System.out.print("Enter room number: ");
                    while (!sc.hasNextInt()) {
                        System.out.print("Enter a valid room number: ");
                        sc.next();
                    }
                    int roomNumber = sc.nextInt();

                    System.out.print("Enter number of days: ");
                    while (!sc.hasNextInt()) {
                        System.out.print("Enter a valid number of days: ");
                        sc.next();
                    }
                    int days = sc.nextInt();
                    sc.nextLine();

                    hotel.bookRoom(name, phone, roomNumber, days);
                    break;

                case 3:
                    System.out.print("Enter booking ID to cancel: ");
                    while (!sc.hasNextInt()) {
                        System.out.print("Enter a valid booking ID: ");
                        sc.next();
                    }
                    hotel.cancelBooking(sc.nextInt());
                    sc.nextLine();
                    break;

                case 4:
                    System.out.print("Enter booking ID: ");
                    while (!sc.hasNextInt()) {
                        System.out.print("Enter a valid booking ID: ");
                        sc.next();
                    }
                    hotel.showBookingDetails(sc.nextInt());
                    sc.nextLine();
                    break;

                case 5:
                    hotel.showAllRooms();
                    break;

                case 6:
                    hotel.showAllBookings();
                    break;

                case 0:
                    System.out.println("Thank you for using Hotel Room Booking System!");
                    break;

                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        } while (choice != 0);

        sc.close();
    }
}
