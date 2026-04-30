import java.util.*;

public class Main {
    public static void main(String[] args) {
        Map<String, String> emp = new HashMap<>();
        emp.put("E1", "Ravi");
        emp.put("E2", "Asha");
        emp.put("E3", "Neha");

        emp.put("E2", "Asha Kumar");
        emp.remove("E3");
        System.out.println("Search E1: " + emp.get("E1"));

        List<Map.Entry<String, String>> list = new ArrayList<>(emp.entrySet());
        list.sort(Comparator.comparing(Map.Entry::getValue));
        for (Map.Entry<String, String> e : list) {
            System.out.println(e.getKey() + " -> " + e.getValue());
        }
    }
}
