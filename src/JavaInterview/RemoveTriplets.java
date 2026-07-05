package JavaInterview;

public class RemoveTriplets {

    public static String removeTriplets(String str) {

        char[] arr = str.toCharArray();
        int n = arr.length;

        for (int i = 0; i < n; i++) {

            if (arr[i] == '0')
                continue;

            int count = 0;

            // Count frequency
            for (int j = 0; j < n; j++) {
                if (arr[i] == arr[j]) {
                    count++;
                }
            }

            if (count >= 3) {

                int remainder = count % 3;
                int toRemove = count - remainder;
                int removed = 0;

                // Remove only required number
                for (int j = 0; j < n && removed < toRemove; j++) {
                    if (arr[j] == arr[i]) {
                        arr[j] = '0';
                        removed++;
                    }
                }
            }
        }

        // Build result
        char[] result = new char[n];
        int index = 0;

        for (int i = 0; i < n; i++) {
            if (arr[i] != '0') {
                result[index++] = arr[i];
            }
        }

        return new String(result, 0, index);
    }

    public static void main(String[] args) {
        System.out.println(removeTriplets("112234556223223223333"));
    }
}