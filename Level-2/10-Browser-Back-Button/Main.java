import java.util.*;

public class Main {
    static ArrayDeque<String> history = new ArrayDeque<>();

    public static void main(String[] args) {
        visitPage("home");
        visitPage("news");
        visitPage("sports");
        visitPage("music");
        visitPage("profile");

        System.out.println("Back: " + goBack());
        System.out.println("Back: " + goBack());
        System.out.println("Current: " + getCurrentPage());
    }

    static void visitPage(String url) {
        history.push(url);
    }

    static String goBack() {
        return history.isEmpty() ? null : history.pop();
    }

    static String getCurrentPage() {
        return history.isEmpty() ? null : history.peek();
    }
}
