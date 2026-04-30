import java.util.*;

public class Main {
    public static void main(String[] args) {
        String sentence = "Java is fun, and Java is powerful!";
        sentence = sentence.toLowerCase().replaceAll("[^a-z ]", "");
        String[] words = sentence.trim().split("\\s+");

        Map<String, Integer> freq = new HashMap<>();
        for (String w : words) {
            freq.put(w, freq.getOrDefault(w, 0) + 1);
        }

        List<Map.Entry<String, Integer>> list = new ArrayList<>(freq.entrySet());
        list.sort((a, b) -> {
            int c = b.getValue().compareTo(a.getValue());
            return c != 0 ? c : a.getKey().compareTo(b.getKey());
        });

        for (Map.Entry<String, Integer> e : list) {
            System.out.println(e.getKey() + " -> " + e.getValue());
        }
    }
}
