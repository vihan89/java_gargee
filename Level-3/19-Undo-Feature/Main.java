import java.util.*;

public class Main {
    static ArrayDeque<String> undo = new ArrayDeque<>();

    public static void main(String[] args) {
        pushState("One");
        pushState("One Two");
        pushState("One Two Three");
        pushState("One Two Three Four");
        pushState("One Two Three Four Five");

        undoOnce();
        undoOnce();
        undoOnce();
    }

    static void pushState(String state) {
        undo.push(state);
    }

    static void undoOnce() {
        if (undo.isEmpty()) {
            System.out.println("Nothing to undo");
            return;
        }
        String state = undo.pop();
        System.out.println("Restored: " + state);
        System.out.println("Current: " + (undo.isEmpty() ? "" : undo.peek()));
    }
}
