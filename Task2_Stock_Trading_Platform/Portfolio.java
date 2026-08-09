import java.util.ArrayList;

public class Portfolio {

    private ArrayList<Stock> portfolio;

    // Constructor
    public Portfolio() {
        portfolio = new ArrayList<>();
    }

    // Buy Stock Method
    public void buyStock(String companyName, double price, int quantity) {

        for (Stock stock : portfolio) {

            if (stock.getCompanyName().equalsIgnoreCase(companyName)) {

                stock.setQuantity(stock.getQuantity() + quantity);

                System.out.println("Stock updated successfully!");

                return;
            }
        }

        portfolio.add(new Stock(companyName, price, quantity));

        System.out.println("Stock purchased successfully!");
    }

    // Sell Stock Method
    public void sellStock(String companyName, int quantity) {

        for (Stock stock : portfolio) {

            if (stock.getCompanyName().equalsIgnoreCase(companyName)) {

                if (stock.getQuantity() >= quantity) {

                    stock.setQuantity(stock.getQuantity() - quantity);

                    System.out.println("Stock sold successfully!");

                    if (stock.getQuantity() == 0) {
                        portfolio.remove(stock);
                    }

                } else {
                    System.out.println("Not enough quantity to sell!");
                }

                return;
            }
        }

        System.out.println("Stock not found!");
    }

    public void displayPortfolio() {

    if (portfolio.isEmpty()) {
        System.out.println("\nPortfolio is empty.");
        return;
    }

    System.out.println("\n===== Portfolio =====");

    for (Stock stock : portfolio) {

        System.out.println("Company : " + stock.getCompanyName());
        System.out.println("Price    : ₹" + stock.getPrice());
        System.out.println("Quantity : " + stock.getQuantity());

        double totalValue = stock.getPrice() * stock.getQuantity();

        System.out.println("Investment Value : ₹" + totalValue);

        System.out.println("-----------------------------");
    }

}

}