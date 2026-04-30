import java.util.*;

public class Main {
    public static void main(String[] args) {
        ArrayDeque<String> orders = new ArrayDeque<>();
        orders.offer("O1");
        orders.offer("O2");
        orders.offer("O3");
        orders.offer("O4");
        orders.offer("O5");
        orders.offer("O6");

        int cycle = 0;
        while (!orders.isEmpty()) {
            String processed = orders.poll();
            System.out.println("Processed: " + processed);
            System.out.println("Queue: " + orders);

            if (cycle == 1) {
                orders.offer("O7");
                orders.offer("O8");
                System.out.println("New orders added: " + orders);
            }
            cycle++;
        }
    }
}
