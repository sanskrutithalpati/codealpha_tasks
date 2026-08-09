import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Hotel hotel = new Hotel();

        // Adding rooms
        hotel.addRoom(101, "Standard", 1000);
        hotel.addRoom(102, "Standard", 1000);
        hotel.addRoom(201, "Deluxe", 2000);
        hotel.addRoom(202, "Deluxe", 2000);
        hotel.addRoom(301, "Suite", 3500);

        int choice;

        do {

            System.out.println("\n===== Hotel Reservation System =====");
            System.out.println("1. View Available Rooms");
            System.out.println("2. Book Room");
            System.out.println("3. Cancel Reservation");
            System.out.println("4. View Bookings");
            System.out.println("5. Exit");

            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice) {

                case 1:

                    hotel.displayRooms();

                    break;

                case 2:

                    System.out.print("Enter Room Number: ");
                    int roomNumber = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter Customer Name: ");
                    String customerName = sc.nextLine();

                    System.out.print("Enter Number of Days: ");
                    int days = sc.nextInt();

                    hotel.bookRoom(roomNumber, customerName, days);

                    break;

                case 3:

                    System.out.print("Enter Room Number to Cancel: ");
                    roomNumber = sc.nextInt();

                    hotel.cancelReservation(roomNumber);

                    break;

                case 4:

                    hotel.displayReservations();

                    break;

                case 5:

                    System.out.println("Thank you for using Hotel Reservation System!");

                    break;

                default:

                    System.out.println("Invalid choice!");

            }

        } while (choice != 5);

        sc.close();
    }
}