import java.util.*;

public class Main {
    public static void main(String[] args) {
        Set<String> voterIds = new HashSet<>();
        String[] incoming = {"V1", "V2", "V3", "V4", "V2", "V5", "V6", "V3", "V7", "V1"};

        for (String id : incoming) {
            if (voterIds.add(id)) {
                System.out.println(id + ": Vote accepted");
            } else {
                System.out.println(id + ": Duplicate vote rejected");
            }
        }
    }
}
