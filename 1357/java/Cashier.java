import java.util.HashMap;
import java.util.Map;

class Cashier {

    private final int n;
    private final double discount;
    private final Map<Integer, Double> prices;
    private int clients = 0;

    public Cashier(int n, int discount, int[] products, int[] prices) {
        this.n = n;
        this.discount = (100 - discount) / 100D;
        this.prices = new HashMap<>();
        for (int i = 0; i < products.length; i++) {
            this.prices.put(products[i], 1D * prices[i]);
        }
    }

    public double getBill(int[] product, int[] amount) {
        clients++;
        double bill = 0D;
        for (int i = 0; i < product.length; i++) {
            bill += (prices.get(product[i]) * amount[i]);
        }
        if (clients % n == 0) {
            bill *= discount;
        }
        return bill;
    }

}
