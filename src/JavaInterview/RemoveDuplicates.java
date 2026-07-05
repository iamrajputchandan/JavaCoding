package JavaInterview;

import java.util.*;

public class RemoveDuplicates {
    public static int[] removeDuplicates(int[] arr) {
        // Use LinkedHashSet to preserve order
        Set<Integer> set = new LinkedHashSet<>();
        for (int num : arr) {
            set.add(num);
        }

        // Convert set back to array
        int[] result = new int[set.size()];
        int i = 0;
        for (int num : set) {
            result[i++] = num;
        }
        return result;
    }

    public static void main(String[] args) {
        int[] arr = {10, 20, 20, 30, 40, 40, 50};

        int[] uniqueArr = removeDuplicates(arr);

        System.out.println("Original: " + Arrays.toString(arr));
        System.out.println("Unique  : " + Arrays.toString(uniqueArr));
    }
}
