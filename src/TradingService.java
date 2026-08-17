public class TradingService {

    private Market market;

    public TradingService(Market market) {
        this.market = market;
    }

    public void buyStock(User user, String symbol, int quantity) {

        // 1. Validate quantity
        if (quantity <= 0) {
            System.out.println("Quantity must be greater than zero.");
            return;
        }

        // 2. Find stock
        Stock stock = market.findStock(symbol);

        if (stock == null) {
            System.out.println("Stock not found.");
            return;
        }

        // 3. Calculate total cost
        double totalCost = stock.getPrice() * quantity;

        System.out.println("\n===== BUY ORDER =====");
        System.out.println("Stock: " + stock.getSymbol());
        System.out.println("Price: ₹" + stock.getPrice());
        System.out.println("Quantity: " + quantity);
        System.out.println("Total Cost: ₹" + totalCost);

        // 4. Check user balance
        if (totalCost > user.getBalance()) {
            System.out.println("Insufficient balance.");
            return;
        }

        // 5. Deduct money
        boolean paymentSuccessful = user.withdraw(totalCost);

        if (!paymentSuccessful) {
            System.out.println("Transaction failed.");
            return;
        }

        // 6. Add stock to portfolio
        user.getPortfolio().buyStock(
                stock.getSymbol(),
                quantity,
                stock.getPrice()
        );

        // 7. Create transaction
        Transaction transaction =
                new Transaction(
                        "BUY",
                        stock.getSymbol(),
                        quantity,
                        stock.getPrice()
                );

        System.out.println("Transaction successful!");

        // 8. Display transaction
        transaction.displayTransaction();

        System.out.println(
                "Remaining Balance: ₹"
                + user.getBalance()
        );
    }
    public void sellStock(User user, String symbol, int quantity) {

    // 1. Validate quantity
    if (quantity <= 0) {
        System.out.println("Quantity must be greater than zero.");
        return;
    }

    // 2. Find stock
    Stock stock = market.findStock(symbol);

    if (stock == null) {
        System.out.println("Stock not found.");
        return;
    }

    // 3. Check portfolio
    int ownedQuantity =
            user.getPortfolio().getQuantity(symbol);

    if (ownedQuantity < quantity) {

        System.out.println(
                "You only own " +
                ownedQuantity +
                " shares of " +
                symbol
        );

        return;
    }

    // 4. Calculate selling amount
    double totalAmount =
            stock.getPrice() * quantity;

    System.out.println("\n===== SELL ORDER =====");
    System.out.println("Stock: " + stock.getSymbol());
    System.out.println("Price: ₹" + stock.getPrice());
    System.out.println("Quantity: " + quantity);
    System.out.println("Total Amount: ₹" + totalAmount);

    // 5. Remove shares
    boolean sellSuccessful =
            user.getPortfolio().sellStock(
                    symbol,
                    quantity
            );

    if (!sellSuccessful) {
        System.out.println("Sell transaction failed.");
        return;
    }

    // 6. Add money to user balance
    user.deposit(totalAmount);

    // 7. Create transaction
    Transaction transaction =
            new Transaction(
                    "SELL",
                    stock.getSymbol(),
                    quantity,
                    stock.getPrice()
            );

    System.out.println("Sell transaction successful!");

    // 8. Display transaction
    transaction.displayTransaction();

    System.out.println(
            "Updated Balance: ₹" +
            user.getBalance()
    );
    }
}