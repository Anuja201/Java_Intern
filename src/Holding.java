public class Holding {

    private String symbol;
    private int quantity;
    private double averagePrice;

    public Holding(
            String symbol,
            int quantity,
            double averagePrice) {

        this.symbol = symbol;
        this.quantity = quantity;
        this.averagePrice = averagePrice;
    }

    public String getSymbol() {
        return symbol;
    }

    public int getQuantity() {
        return quantity;
    }

    public double getAveragePrice() {
        return averagePrice;
    }

    public double getInvestmentValue() {
        return quantity * averagePrice;
    }

    public void addShares(
            int newQuantity,
            double newPrice) {

        double totalOldValue =
                quantity * averagePrice;

        double totalNewValue =
                newQuantity * newPrice;

        quantity += newQuantity;

        averagePrice =
                (totalOldValue + totalNewValue)
                / quantity;
    }

    public void removeShares(int quantityToRemove) {

        quantity -= quantityToRemove;
    }
}