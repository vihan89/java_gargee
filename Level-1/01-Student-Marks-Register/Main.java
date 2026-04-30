import java.util.*;

public class Main {
    public static void main(String[] args) {
        List<Integer> marks = new ArrayList<>(Arrays.asList(78, 85, 90, 67, 88, 92, 73, 81, 95, 60));
        System.out.println("Marks: " + marks);

        int max = Collections.max(marks);
        int min = Collections.min(marks);
        int sum = 0;
        for (int m : marks) {
            sum += m;
        }
        double avg = (double) sum / marks.size();

        System.out.println("Max: " + max);
        System.out.println("Min: " + min);
        System.out.println("Average: " + avg);
    }
}
