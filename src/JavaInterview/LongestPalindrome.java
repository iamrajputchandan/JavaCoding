package JavaInterview;

public class LongestPalindrome {

    public static void main(String[] args) {

        String str = "babadtrdtfkjshdfkjshdfkjnamantest";
        String longest = "";

        for (int i = 0; i < str.length(); i++) {

            for (int j = i + 1; j <= str.length(); j++) {

                String sub = str.substring(i, j);

                if (isPalindrome(sub)) {

                    if (sub.length() > longest.length()) {
                        longest = sub;
                    }
                }
            }
        }

        System.out.println("Longest Palindrome: " + longest);
    }

    public static boolean isPalindrome(String str) {

        String reversed = new StringBuilder(str).reverse().toString();

        if (str.equals(reversed)) {
            return true;
        }

        return false;
    }
}
