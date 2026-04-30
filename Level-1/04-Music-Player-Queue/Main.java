import java.util.*;

public class Main {
    public static void main(String[] args) {
        LinkedList<String> queue = new LinkedList<>();
        addSongToEnd(queue, "Song A");
        addSongToEnd(queue, "Song B");
        addSongToEnd(queue, "Song C");
        addSongToEnd(queue, "Song D");
        addSongToEnd(queue, "Song E");

        addUrgentSong(queue, "Urgent X");
        playNext(queue);
        playNext(queue);
        playNext(queue);

        System.out.println("Remaining: " + queue);
    }

    static void addUrgentSong(LinkedList<String> queue, String title) {
        queue.addFirst(title);
    }

    static void addSongToEnd(LinkedList<String> queue, String title) {
        queue.addLast(title);
    }

    static void playNext(LinkedList<String> queue) {
        if (!queue.isEmpty()) {
            System.out.println("Playing: " + queue.removeFirst());
        }
    }
}
