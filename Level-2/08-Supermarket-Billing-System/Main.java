import java.util.*;

public class Main {
    public static void main(String[] args) {
        List<Double> prices = new ArrayList<>(Arrays.asList(120.0, 80.0, 150.0, 200.0, 90.0, 75.0));
        Collections.sort(prices);
        System.out.println("Items: " + prices);

        double subtotal = 0.0;
        for (double p : prices) {
            subtotal += p;
        }

        double discount = subtotal > 500 ? subtotal * 0.10 : 0.0;
        double finalAmount = subtotal - discount;

        System.out.println("Subtotal: " + subtotal);
        System.out.println("Discount: " + discount);
        System.out.println("Final: " + finalAmount);
    }
}
