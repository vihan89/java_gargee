import java.util.*;

public class Main {
    static LinkedHashSet<String> history = new LinkedHashSet<>();
    static final int MAX = 5;

    public static void main(String[] args) {
        String[] views = {"P1", "P2", "P3", "P4", "P5", "P2", "P6", "P7"};
        for (String v : views) {
            viewProduct(v);
            System.out.println("History: " + history);
        }
    }

    static void viewProduct(String name) {
        history.remove(name);
        history.add(name);
        if (history.size() > MAX) {
            Iterator<String> it = history.iterator();
            if (it.hasNext()) {
                it.next();
                it.remove();
            }
        }
    }
}
