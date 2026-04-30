import java.util.*;

public class Main {
    public static void main(String[] args) {
        ArrayDeque<String> queue = new ArrayDeque<>();
        queue.offer("P1");
        queue.offer("P2");
        queue.offer("P3");
        queue.offer("P4");
        queue.offer("P5");
        queue.offer("P6");

        for (int i = 0; i < 3; i++) {
            System.out.println("Now serving: " + queue.poll());
        }

        queue.offer("P7");
        queue.offer("P8");

        while (!queue.isEmpty()) {
            System.out.println("Now serving: " + queue.poll());
        }
    }
}
