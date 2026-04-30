import java.util.*;

class Product {
    String id, name;
    double price;
    Product(String id, String name, double price) {
        this.id = id; this.name = name; this.price = price;
    }
    public String toString() { return id + "-" + name + "-" + price; }
}

public class Main {
    public static void main(String[] args) {
        List<Product> list = new ArrayList<>();
        add(list, new Product("P1", "Pen", 10));
        add(list, new Product("P2", "Book", 50));
        add(list, new Product("P3", "Bag", 700));

        updatePrice(list, "P2", 60);
        remove(list, "P1");

        list.sort(Comparator.comparing(p -> p.price));
        System.out.println("By price: " + list);
        list.sort(Comparator.comparing(p -> p.name));
        System.out.println("By name: " + list);
    }

    static void add(List<Product> list, Product p) { list.add(p); }

    static void updatePrice(List<Product> list, String id, double price) {
        for (Product p : list) if (p.id.equals(id)) { p.price = price; break; }
    }

    static void remove(List<Product> list, String id) {
        list.removeIf(p -> p.id.equals(id));
    }
}
