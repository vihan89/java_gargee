import java.util.*;

public class Main {
    public static void main(String[] args) {
        TreeMap<String, String> contacts = new TreeMap<>();
        contacts.put("Asha", "9001");
        contacts.put("Ravi", "9002");
        contacts.put("Neha", "9003");
        contacts.put("Imran", "9004");
        contacts.put("Kiran", "9005");
        contacts.put("Sara", "9006");
        contacts.put("Vikram", "9007");
        contacts.put("Pooja", "9008");

        for (Map.Entry<String, String> e : contacts.entrySet()) {
            System.out.println(e.getKey() + " -> " + e.getValue());
        }

        System.out.println("Get Neha: " + contacts.get("Neha"));
        System.out.println("A..M range: " + contacts.subMap("A", "M"));
    }
}
