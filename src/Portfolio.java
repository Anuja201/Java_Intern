import java.util.HashMap;
import java.util.Map;

public class Portfolio {

    private Map<String, Holding> holdings;

    public Portfolio() {
        holdings = new HashMap<>();
    }

    public void buyStock(
            String symbol,
            int quantity,
            double price) {

        if (quantity <= 0) {
            System.out.println(
                    "Quantity must be greater than zero."
            );
            return;
        }

        Holding holding = holdings.get(symbol);

        if (holding == null) {

            holding = new Holding(
                    symbol,
                    quantity,
                    price
            );

            holdings.put(symbol, holding);

        } else {

            holding.addShares(
                    quantity,
                    price
            );
        }

        System.out.println(
                "Bought " +
                quantity +
                " shares of " +
                symbol
        );
    }

    public boolean sellStock(
            String symbol,
            int quantity) {

        if (quantity <= 0) {
            System.out.println(
                    "Quantity must be greater than zero."
            );
            return false;
        }

        Holding holding = holdings.get(symbol);

        if (holding == null ||
                holding.getQuantity() < quantity) {

            System.out.println(
                    "Not enough shares of " +
                    symbol
            );

            return false;
        }

        holding.removeShares(quantity);

        if (holding.getQuantity() == 0) {
            holdings.remove(symbol);
        }

        System.out.println(
                "Sold " +
                quantity +
                " shares of " +
                symbol
        );

        return true;
    }

    public int getQuantity(String symbol) {

        Holding holding =
                holdings.get(symbol);

        if (holding == null) {
            return 0;
        }

        return holding.getQuantity();
    }

    public double getTotalInvestment() {

        double total = 0;

        for (Holding holding : holdings.values()) {

            total += holding.getInvestmentValue();
        }

        return total;
    }

    public double getCurrentValue(Market market) {

        double total = 0;

        for (Holding holding : holdings.values()) {

            Stock stock =
                    market.findStock(
                            holding.getSymbol()
                    );

            if (stock != null) {

                total +=
                        holding.getQuantity()
                        * stock.getPrice();
            }
        }

        return total;
    }

    public void displayPortfolio(Market market) {

        System.out.println(
                "\n========== MY PORTFOLIO =========="
        );

        if (holdings.isEmpty()) {

            System.out.println(
                    "Portfolio is empty."
            );

            return;
        }

        System.out.println(
                "Symbol | Quantity | Avg Price | Current Price | Value"
        );

        System.out.println(
                "------------------------------------------------------"
        );

        for (Holding holding : holdings.values()) {

            Stock stock =
                    market.findStock(
                            holding.getSymbol()
                    );

            if (stock != null) {

                double currentValue =
                        holding.getQuantity()
                        * stock.getPrice();

                System.out.println(
                        holding.getSymbol()
                        + " | "
                        + holding.getQuantity()
                        + " | ₹"
                        + holding.getAveragePrice()
                        + " | ₹"
                        + stock.getPrice()
                        + " | ₹"
                        + currentValue
                );
            }
        }
    }

    public void displayPerformance(Market market) {

        double investment =
                getTotalInvestment();

        double currentValue =
                getCurrentValue(market);

        double profitLoss =
                currentValue - investment;

        double returnPercentage = 0;

        if (investment > 0) {

            returnPercentage =
                    (profitLoss / investment) * 100;
        }

        System.out.println(
                "\n========== PORTFOLIO PERFORMANCE =========="
        );

        System.out.println(
                "Total Investment : ₹" + investment
        );

        System.out.println(
                "Current Value    : ₹" + currentValue
        );

        System.out.println(
                "Profit/Loss      : ₹" + profitLoss
        );

        System.out.println(
                "Return           : "
                + returnPercentage
                + "%"
        );
    }
}