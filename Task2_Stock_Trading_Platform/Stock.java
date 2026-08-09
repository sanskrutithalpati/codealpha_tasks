public class Stock {

    // Instance variables
    private String companyName;
    private double price;
    private int quantity;

    // Constructor
    public Stock(String companyName, double price, int quantity) {
        this.companyName = companyName;
        this.price = price;
        this.quantity = quantity;
    }

    // Getters
    public String getCompanyName() {
        return companyName;
    }

    public double getPrice() {
        return price;
    }

    public int getQuantity() {
        return quantity;
    }

    // Setter for quantity
    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }
}