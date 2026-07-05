package InterviewPractice;

public class LongestSubstring {

    public static void main(String[] args) {

        String str = "abcabcbb";

        int left = 0;
        int maxLength = 0;
        int startIndex = 0;  // to track starting index of longest substring

        boolean[] visited = new boolean[256];

        for (int right = 0; right < str.length(); right++) {

            while (visited[str.charAt(right)]) {
                visited[str.charAt(left)] = false;
                left++;
            }

            visited[str.charAt(right)] = true;

            int currentLength = right - left + 1;

            if (currentLength > maxLength) {
                maxLength = currentLength;
                startIndex = left;
            }
        }

        String longestSubstring = str.substring(startIndex, startIndex + maxLength);

        System.out.println("Longest Substring: " + longestSubstring);
        System.out.println("Length: " + maxLength);
    }
}