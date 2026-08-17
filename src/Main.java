import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        // Create market
        Market market = new Market();

        // Create user
        User user = new User("Anuja", 50000);

        // Create trading service
        TradingService tradingService =
                new TradingService(market);

        int choice;

        System.out.println(
                "================================="
        );
        System.out.println(
                "      STOCK TRADING PLATFORM"
        );
        System.out.println(
                "================================="
        );

        System.out.println(
                "\nWelcome, " + user.getName() + "!"
        );

        do {

            System.out.println(
                    "\n========== MENU =========="
            );

            System.out.println("1. View Market");
            System.out.println("2. Buy Stock");
            System.out.println("3. Sell Stock");
            System.out.println("4. View Portfolio");
            System.out.println("5. View Balance");
            System.out.println("6. Portfolio Performance");
            System.out.println("7. Update Market Prices");
            System.out.println("8. Exit");

            System.out.print("\nEnter your choice: ");

            choice = scanner.nextInt();

            switch (choice) {

                case 1:
                    market.displayMarket();
                    break;

                case 2:

                    System.out.print(
                            "Enter stock symbol: "
                    );

                    String buySymbol =
                            scanner.next();

                    System.out.print(
                            "Enter quantity: "
                    );

                    int buyQuantity =
                            scanner.nextInt();

                    tradingService.buyStock(
                            user,
                            buySymbol,
                            buyQuantity
                    );

                    break;

                case 3:

                    System.out.print(
                            "Enter stock symbol: "
                    );

                    String sellSymbol =
                            scanner.next();

                    System.out.print(
                            "Enter quantity: "
                    );

                    int sellQuantity =
                            scanner.nextInt();

                    tradingService.sellStock(
                            user,
                            sellSymbol,
                            sellQuantity
                    );

                    break;

                case 4:

                    user.getPortfolio()
                            .displayPortfolio(market);

                    break;

                case 5:

                    System.out.println(
                            "\nCurrent Balance: ₹"
                            + user.getBalance()
                    );

                    break;
                case 6:

                    user.getPortfolio()
                    .displayPerformance(market);

                    break;
                case 7:

                    market.updatePrices();

                    break;
                case 8:

                    System.out.println(
                            "\nThank you for using "
                            + "Stock Trading Platform!"
                    );

                    break;

                default:

                    System.out.println(
                            "Invalid choice. "
                            + "Please try again."
                    );
            }

        } while (choice != 8);

        scanner.close();
    }
}