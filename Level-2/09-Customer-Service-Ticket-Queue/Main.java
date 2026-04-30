import java.util.*;

public class Main {
    public static void main(String[] args) {
        LinkedList<String> tickets = new LinkedList<>();
        tickets.offer("T1");
        tickets.offer("T2");
        tickets.offer("T3");
        tickets.offer("T4");
        tickets.offer("T5");
        System.out.println("Queue: " + tickets);

        System.out.println("Processing: " + tickets.poll());
        System.out.println("Processing: " + tickets.poll());
        System.out.println("Queue: " + tickets);

        tickets.offer("T6");
        tickets.offer("T7");
        System.out.println("Queue: " + tickets);
    }
}
