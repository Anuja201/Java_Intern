import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class Market {

    private List<Stock> stocks;

    public Market() {
        stocks = new ArrayList<>();

        stocks.add(new Stock("AAPL", "Apple", 180.50));
        stocks.add(new Stock("MSFT", "Microsoft", 420.30));
        stocks.add(new Stock("GOOG", "Google", 175.20));
        stocks.add(new Stock("AMZN", "Amazon", 185.60));
        stocks.add(new Stock("TSLA", "Tesla", 250.40));
    }

    public void displayMarket() {

        System.out.println("\n========== MARKET ==========");
        System.out.println("Symbol | Company | Price");
        System.out.println("----------------------------");

        for (Stock stock : stocks) {
            stock.displayStock();
        }
    }

    public Stock findStock(String symbol) {

        for (Stock stock : stocks) {

            if (stock.getSymbol().equalsIgnoreCase(symbol)) {
                return stock;
            }
        }

        return null;
    }
    public void updatePrices() {

        Random random = new Random();

        System.out.println(
                "\n===== MARKET PRICE UPDATE ====="
        );

        for (Stock stock : stocks) {

            double oldPrice = stock.getPrice();

            // Random change between -5% and +5%
            double percentageChange =
                    (random.nextDouble() * 10) - 5;

            double newPrice =
                    oldPrice +
                    (oldPrice * percentageChange / 100);

            // Keep price positive
            if (newPrice < 1) {
                newPrice = 1;
            }

            stock.setPrice(
                    Math.round(newPrice * 100.0) / 100.0
            );

            System.out.println(
                    stock.getSymbol()
                    + ": ₹"
                    + oldPrice
                    + " → ₹"
                    + stock.getPrice()
            );
        }
    }

}