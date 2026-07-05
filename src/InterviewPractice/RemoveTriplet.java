package InterviewPractice;

public class RemoveTriplet {

    public static void main(String[] args) {

        String num = "112234556223223223333";
        char[] arr = num.toCharArray();
        int n = arr.length;

        boolean[] isCounted = new boolean[n];

        for(int i = 0; i < n; i++) {

            if(isCounted[i] || arr[i] == '0')
                continue;

            char current = arr[i];
            int count = 0;

            // Count frequency
            for(int j = 0; j < n; j++) {
                if(arr[j] == current) {
                    count++;
                }
            }

            // Remove extra occurrences
            if(count >= 3) {

                int remainder = count % 3;
                int toRemove = count - remainder;
                int removed = 0;

                for(int j = 0; j < n && removed < toRemove; j++) {
                    if(arr[j] == current) {
                        arr[j] = '0';
                        removed++;
                    }
                }
            }

            // Mark remaining occurrences as counted
            for(int j = 0; j < n; j++) {
                if(arr[j] == current) {
                    isCounted[j] = true;
                }
            }
        }

        // ✅ Build result your way
        char[] result = new char[n];
        int index = 0;

        for (int i = 0; i < n; i++) {
            if (arr[i] != '0') {
                result[index++] = arr[i];
            }
        }

        String finalResult = new String(result, 0, index);
        
        System.out.println(finalResult);
    }
}