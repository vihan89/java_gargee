class Product {
    String productId, name;
    double price;

    Product(String productId, String name, double price) {
        this.productId = productId;
        this.name = name;
        this.price = price;
    }

    double applyDiscount() { return price; }
}

class Electronics extends Product {
    int warrantyPeriod;
    Electronics(String id, String name, double price, int warrantyPeriod) {
        super(id, name, price);
        this.warrantyPeriod = warrantyPeriod;
    }
    @Override double applyDiscount() { return price * 0.90; }
}

class Clothing extends Product {
    String size;
    Clothing(String id, String name, double price, String size) {
        super(id, name, price);
        this.size = size;
    }
    @Override double applyDiscount() { return price * 0.80; }
}

class Groceries extends Product {
    String expiryDate;
    Groceries(String id, String name, double price, String expiryDate) {
        super(id, name, price);
        this.expiryDate = expiryDate;
    }
    @Override double applyDiscount() { return price * 0.95; }
}

public class Main {
    public static void main(String[] args) {
        Product e = new Electronics("E1", "Phone", 20000, 12);
        Product c = new Clothing("C1", "T-Shirt", 1200, "M");
        Product g = new Groceries("G1", "Rice", 900, "2026-12-31");

        System.out.println("Electronics: " + e.applyDiscount());
        System.out.println("Clothing: " + c.applyDiscount());
        System.out.println("Groceries: " + g.applyDiscount());
    }
}
