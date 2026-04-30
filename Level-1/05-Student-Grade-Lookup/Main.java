import java.util.*;

public class Main {
    public static void main(String[] args) {
        Map<String, String> grades = new HashMap<>();
        grades.put("R001", "A");
        grades.put("R002", "B");
        grades.put("R003", "A+");
        grades.put("R004", "C");
        grades.put("R005", "B+");
        grades.put("R006", "A");

        System.out.println("R003: " + grades.get("R003"));
        System.out.println("R999: " + grades.getOrDefault("R999", "Not Found"));

        for (Map.Entry<String, String> e : grades.entrySet()) {
            System.out.println(e.getKey() + " -> " + e.getValue());
        }
    }
}
