import java.util.*;

public class Main {
    public static void main(String[] args) {
        Integer[] nums = {5, 1, 9, 3, 7};
        String[] words = {"banana", "apple", "mango", "cherry"};

        Arrays.sort(nums);
        Arrays.sort(words);
        System.out.println("Asc nums: " + Arrays.toString(nums));
        System.out.println("Asc words: " + Arrays.toString(words));

        Arrays.sort(nums, Collections.reverseOrder());
        Arrays.sort(words, Collections.reverseOrder());
        System.out.println("Desc nums: " + Arrays.toString(nums));
        System.out.println("Desc words: " + Arrays.toString(words));
    }
}
