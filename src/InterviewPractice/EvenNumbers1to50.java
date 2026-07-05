package InterviewPractice;

import java.util.Arrays;

public class EvenNumbers1to50 {

    public static void main(String[] args) {

        int[] arr = new int[25];  // 50/2 = 25 even numbers
        int index = 0;

        for(int i = 1; i <= 50; i++) {
            if(i % 2 == 0) {
                arr[index++] = i;
            }
        }

        System.out.println(Arrays.toString(arr));
    }
}