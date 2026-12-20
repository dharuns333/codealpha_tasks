import java.util.*;

// Stock class
 class Stock {
    String name;
    double price;

    Stock(String name, double price) {
        this.name = name;
        this.price = price;
    }
}

// User class
 class User {
    String username;
    double balance;
    int shares;

    User(String username, double balance) {
        this.username = username;
        this.balance = balance;
        this.shares = 0;
    }
}

public class StockTradingPlatform {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Stock stock = new Stock("TCS", 3500);
        User user = new User("Investor", 20000);

        int choice;

        do {
            System.out.println("\n--- Stock Trading Platform ---");
            System.out.println("1. View Stock Price");
            System.out.println("2. Buy Stock");
            System.out.println("3. Sell Stock");
            System.out.println("4. View Portfolio");
            System.out.println("5. Exit");
            System.out.print("Enter choice: ");

            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.println("Stock: " + stock.name);
                    System.out.println("Price: ₹" + stock.price);
                    break;

                case 2:
                    System.out.print("Enter shares to buy: ");
                    int buy = sc.nextInt();
                    double cost = buy * stock.price;

                    if (cost <= user.balance) {
                        user.balance -= cost;
                        user.shares += buy;
                        System.out.println("Stock bought successfully!");
                    } else {
                        System.out.println("Insufficient balance!");
                    }
                    break;

                case 3:
                    System.out.print("Enter shares to sell: ");
                    int sell = sc.nextInt();

                    if (sell <= user.shares) {
                        user.balance += sell * stock.price;
                        user.shares -= sell;
                        System.out.println("Stock sold successfully!");
                    } else {
                        System.out.println("Not enough shares!");
                    }
                    break;

                case 4:
                    System.out.println("\n--- Portfolio ---");
                    System.out.println("User: " + user.username);
                    System.out.println("Shares: " + user.shares);
                    System.out.println("Balance: ₹" + user.balance);
                    System.out.println("Investment Value: ₹" + (user.shares * stock.price));
                    break;

                case 5:
                    System.out.println("Thank you for trading!");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 5);

        sc.close();
    }
}
