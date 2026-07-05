package JavaInterview;

public class LongestPalindromeSimple {

	public static String longestPalindrome(String s) {

        // Step 1: remove non-alphanumeric characters
        String str = s.replaceAll("[^a-zA-Z0-9]", "").toLowerCase();

        int maxLen = 0;
        String result = "";

        // Step 2: check all substrings
        for (int i = 0; i < str.length(); i++) {
            for (int j = i; j < str.length(); j++) {

                int left = i;
                int right = j;
                boolean isPalindrome = true;

                while (left < right) {
                    if (str.charAt(left) != str.charAt(right)) {
                        isPalindrome = false;
                        break;
                    }
                    left++;
                    right--;
                }

                if (isPalindrome && (j - i + 1) > maxLen) {
                    maxLen = j - i + 1;
                    result = str.substring(i, j + 1);
                }
            }
        }

        return result;
    }

    public static void main(String[] args) {
        String input = "A man, a plan, a canal: Panama";
        System.out.println(longestPalindrome(input));
    }
}
