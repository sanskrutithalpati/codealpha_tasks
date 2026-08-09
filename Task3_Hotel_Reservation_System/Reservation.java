public class Reservation {

    private String customerName;
    private int roomNumber;
    private String category;
    private double price;
    private int days;

    // Constructor
    public Reservation(String customerName, int roomNumber,
                       String category, double price, int days) {

        this.customerName = customerName;
        this.roomNumber = roomNumber;
        this.category = category;
        this.price = price;
        this.days = days;
    }

    // Getters
    public String getCustomerName() {
        return customerName;
    }

    public int getRoomNumber() {
        return roomNumber;
    }

    public String getCategory() {
        return category;
    }

    public double getPrice() {
        return price;
    }

    public int getDays() {
        return days;
    }

    // Calculate total payment
    public double getTotalAmount() {
        return price * days;
    }
}