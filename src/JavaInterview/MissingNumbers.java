package JavaInterview;

public class MissingNumbers {
    public static void main(String[] args) {

        int[] arr = {2, 3, 8, 9};

        int max = arr[arr.length - 1];

        for (int i = 1; i <= max; i++) {

            boolean found = false;

            for (int j = 0; j < arr.length; j++) {
                if (arr[j] == i) {
                    found = true;
                    break;
                }
            }

            if (!found) {
                System.out.print(i + " ");
            }
        }
    }
}