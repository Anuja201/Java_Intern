public class Main {

    public static void main(String[] args) {

        Stock apple = new Stock("AAPL", "Apple", 180.50);
        Stock microsoft = new Stock("MSFT", "Microsoft", 420.30);
        Stock google = new Stock("GOOG", "Google", 175.20);

        apple.displayStock();
        apple.setPrice(185.75);
        apple.displayStock();
        microsoft.displayStock();
        google.displayStock();
    }
}