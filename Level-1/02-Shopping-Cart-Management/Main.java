import java.util.*;

public class Main {
    public static void main(String[] args) {
        List<String> cart = new ArrayList<>();
        addItem(cart, "Phone");
        addItem(cart, "Charger");
        addItem(cart, "Cover");
        addItem(cart, "Earbuds");
        addItem(cart, "PowerBank");

        removeItem(cart, "Cover");
        displayCart(cart);
    }

    static void addItem(List<String> cart, String item) {
        cart.add(item);
    }

    static void removeItem(List<String> cart, String item) {
        if (cart.contains(item)) {
            cart.remove(item);
        }
    }

    static void displayCart(List<String> cart) {
        System.out.println("Cart: " + cart);
        System.out.println("Items: " + cart.size());
        System.out.println("Empty: " + cart.isEmpty());
    }
}
