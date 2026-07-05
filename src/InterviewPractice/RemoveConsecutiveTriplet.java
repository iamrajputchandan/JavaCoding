package InterviewPractice;

public class RemoveConsecutiveTriplet {

    public static void main(String[] args) {

        String num = "1228882333444555";
        char[] arr = num.toCharArray();
        int n = arr.length;

        boolean tripletFound;

        do {
            tripletFound = false;

            // Remove consecutive triplets
            for(int i = 0; i < n - 2; i++) {
                if(arr[i] != '0' &&
                   arr[i] == arr[i+1] &&
                   arr[i] == arr[i+2]) {

                    arr[i] = arr[i+1] = arr[i+2] = '0';
                    tripletFound = true;
                }
            }

            // 🔥 Compact the array (shift left)
            int index = 0;
            for(int i = 0; i < n; i++) {
                if(arr[i] != '0') {
                    arr[index++] = arr[i];
                }
            }

            // Fill remaining with '0'
            while(index < n) {
                arr[index++] = '0';
            }
            //System.out.println(arr);

        } while(tripletFound);

        // Build final result
        String result = "";
        for(int i = 0; i < n; i++) {
            if(arr[i] != '0') {
                result += arr[i];
            }
        }

        System.out.println(result);
    }
}