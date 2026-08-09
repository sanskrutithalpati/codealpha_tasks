import java.util.ArrayList;

public class Hotel {

    private ArrayList<Room> rooms;
    private ArrayList<Reservation> reservations;

    // Constructor
    public Hotel() {
        rooms = new ArrayList<>();
        reservations = new ArrayList<>();
    }

    public void addRoom(int roomNumber, String category, double price) {

    rooms.add(new Room(roomNumber, category, price));

}

public void displayRooms() {

    System.out.println("\n===== Available Rooms =====");

    for (Room room : rooms) {

        if (room.isAvailable()) {

            System.out.println("Room Number : " + room.getRoomNumber());
            System.out.println("Category    : " + room.getCategory());
            System.out.println("Price       : ₹" + room.getPrice());
            System.out.println("----------------------------");
        }
    }
}

public void bookRoom(int roomNumber, String customerName, int days) {

    for (Room room : rooms) {

        if (room.getRoomNumber() == roomNumber) {

            if (!room.isAvailable()) {
                System.out.println("Room is already booked.");
                return;
            }

            Reservation reservation = new Reservation(
                    customerName,
                    room.getRoomNumber(),
                    room.getCategory(),
                    room.getPrice(),
                    days
            );

            reservations.add(reservation);

            room.setAvailable(false);

            System.out.println("\nRoom booked successfully!");
            System.out.println("Customer : " + customerName);
            System.out.println("Room     : " + room.getRoomNumber());
            System.out.println("Category : " + room.getCategory());
            System.out.println("Days     : " + days);
            System.out.println("Total Amount : ₹" + reservation.getTotalAmount());

            return;
        }
    }

    System.out.println("Room not found.");
}

public void cancelReservation(int roomNumber) {

    for (Reservation reservation : reservations) {

        if (reservation.getRoomNumber() == roomNumber) {

            reservations.remove(reservation);

            for (Room room : rooms) {

                if (room.getRoomNumber() == roomNumber) {
                    room.setAvailable(true);
                    break;
                }
            }

            System.out.println("Reservation cancelled successfully.");
            return;
        }
    }

    System.out.println("Reservation not found.");
}

public void displayReservations() {

    if (reservations.isEmpty()) {
        System.out.println("\nNo reservations found.");
        return;
    }

    System.out.println("\n===== Booking Details =====");

    for (Reservation reservation : reservations) {

        System.out.println("Customer : " + reservation.getCustomerName());
        System.out.println("Room     : " + reservation.getRoomNumber());
        System.out.println("Category : " + reservation.getCategory());
        System.out.println("Price    : ₹" + reservation.getPrice());
        System.out.println("Days     : " + reservation.getDays());
        System.out.println("Total    : ₹" + reservation.getTotalAmount());
        System.out.println("----------------------------");
    }
}

}