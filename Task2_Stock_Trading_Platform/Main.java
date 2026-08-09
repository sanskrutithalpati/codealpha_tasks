import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Portfolio portfolio = new Portfolio();

        int choice;

        do {

            System.out.println("\n===== Stock Trading Platform =====");
            System.out.println("1. Buy Stock");
            System.out.println("2. Sell Stock");
            System.out.println("3. View Portfolio");
            System.out.println("4. Exit");
            System.out.print("Enter your choice: ");

            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:

                    System.out.print("Enter Company Name: ");
                    String company = sc.nextLine();

                    System.out.print("Enter Price: ");
                    double price = sc.nextDouble();

                    System.out.print("Enter Quantity: ");
                    int quantity = sc.nextInt();

                    portfolio.buyStock(company, price, quantity);

                    break;

                case 2:

                    System.out.print("Enter Company Name: ");
                    company = sc.nextLine();

                    System.out.print("Enter Quantity to Sell: ");
                    quantity = sc.nextInt();

                    portfolio.sellStock(company, quantity);

                    break;

                case 3:

                    portfolio.displayPortfolio();

                    break;

                case 4:

                    System.out.println("Thank You!");

                    break;

                default:

                    System.out.println("Invalid Choice!");

            }

        } while (choice != 4);

        sc.close();
    }
}