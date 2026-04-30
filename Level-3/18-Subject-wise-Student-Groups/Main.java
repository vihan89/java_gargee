import java.util.*;

public class Main {
    static Map<String, ArrayList<String>> groups = new HashMap<>();

    public static void main(String[] args) {
        addStudent("Math", "Asha");
        addStudent("Math", "Ravi");
        addStudent("Math", "Neha");
        addStudent("CS", "Neha");
        addStudent("CS", "Imran");
        addStudent("CS", "Kiran");
        addStudent("Physics", "Asha");
        addStudent("Physics", "Sara");
        addStudent("Physics", "Vikram");

        System.out.println("Math: " + getStudents("Math"));
        System.out.println("Neha subjects: " + findSubjectsOf("Neha"));
    }

    static void addStudent(String subject, String name) {
        groups.computeIfAbsent(subject, k -> new ArrayList<>()).add(name);
    }

    static List<String> getStudents(String subject) {
        return groups.getOrDefault(subject, new ArrayList<>());
    }

    static List<String> findSubjectsOf(String name) {
        List<String> res = new ArrayList<>();
        for (Map.Entry<String, ArrayList<String>> e : groups.entrySet()) {
            if (e.getValue().contains(name)) {
                res.add(e.getKey());
            }
        }
        return res;
    }
}
