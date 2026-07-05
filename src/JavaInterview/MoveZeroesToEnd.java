package JavaInterview;

import java.util.Arrays;
import java.util.Scanner;

public class MoveZeroesToEnd {

    // 🔹 Function 1: Move zeroes in an integer array
    public static void moveZeroesInArray(int[] arr) {
        int index = 0;

        // move non-zero elements forward
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] != 0) {
                arr[index] = arr[i];
                index++;
            }
        }

        // fill remaining positions with zero
        while (index < arr.length) {
            arr[index] = 0;
            index++;
        }

        // print array
        System.out.print("Array result: ");
        for (int num : arr) {
            System.out.print(num + " ");
        }
        System.out.println("\n"+Arrays.toString(arr));
        System.out.println();
    }

    // 🔹 Function 2: Move zeroes in a single integer number
    public static long moveZeroesInNumber(long num) {
        String str = String.valueOf(num);
        StringBuilder result = new StringBuilder();
        int zeroCount = 0;

        for (int i = 0; i < str.length(); i++) {
            char ch = str.charAt(i);

            if (ch == '0') {
                zeroCount++;
            } else {
                result.append(ch);
            }
        }

        // append zeroes at the end
        while (zeroCount-- > 0) {
            result.append('0');
        }

        return Long.parseLong(result.toString());
    }

    // 🔹 Main method
    public static void main(String[] args) {

        // Test case 1: Integer array
        int[] arr = {0, 1, 0, 3, 12};
        moveZeroesInArray(arr);

        // Test case 2: Single integer
        long num = 102030;
        long resultNumber = moveZeroesInNumber(num);
        System.out.println("Number result: " + resultNumber);
    }
}
