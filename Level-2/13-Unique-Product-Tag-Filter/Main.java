import java.util.*;

public class Main {
    public static void main(String[] args) {
        Set<String> tags = new HashSet<>();
        String[] incoming = {"sale", "new", "eco", "sale", "gift", "eco", "premium", "new", "light", "fast"};
        for (String t : incoming) {
            tags.add(t);
        }
        System.out.println("Unique tags: " + tags);
        System.out.println("Count: " + tags.size());

        Set<String> tagsA = new HashSet<>(Arrays.asList("eco", "new", "gift"));
        Set<String> tagsB = new HashSet<>(Arrays.asList("new", "fast", "eco"));
        tagsA.retainAll(tagsB);
        System.out.println("Common tags: " + tagsA);
    }
}
