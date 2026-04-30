import java.util.*;

public class Main {
    public static void main(String[] args) {
        TreeMap<Integer, String> rank = new TreeMap<>();
        rank.put(78, "Asha");
        rank.put(85, "Ravi");
        rank.put(92, "Neha");
        rank.put(67, "Imran");
        rank.put(88, "Kiran");
        rank.put(95, "Sara");

        System.out.println("Rank list (desc):");
        for (Map.Entry<Integer, String> e : rank.descendingMap().entrySet()) {
            System.out.println(e.getKey() + " - " + e.getValue());
        }

        System.out.println("Topper: " + rank.lastKey());
        System.out.println("Weakest: " + rank.firstKey());
    }
}
