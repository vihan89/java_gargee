import java.util.*;

public class Main {
    public static void main(String[] args) {
        List<String> present = new ArrayList<>(Arrays.asList(
                "Asha", "Ravi", "Neha", "Imran", "Kiran", "Sara", "Vikram", "Pooja"
        ));

        String check = "Neha";
        System.out.println("Present list: " + present);
        System.out.println(check + " present? " + present.contains(check));
        System.out.println("Total present: " + present.size());
        System.out.println("Index of " + check + ": " + present.indexOf(check));
    }
}
