package JavaInterview;

import java.util.*;
import java.util.stream.Collectors;

public class RemoveDuplicateChars {

    // 1️⃣ Method 1: Using LinkedHashSet
    // LinkedHashSet automatically removes duplicates and preserves insertion order
    public static String removeDuplicatesUsingSet(String str) {
        LinkedHashSet<Character> set = new LinkedHashSet<>();

        // Add each character to the set (duplicates will be ignored)
        for (char c : str.toCharArray()) {
            set.add(c);
        }

        // Rebuild the string from the set
        StringBuilder sb = new StringBuilder();
        for (char c : set) {
            sb.append(c);
        }

        return sb.toString();
    }

    // 2️⃣ Method 2: Using StringBuilder and indexOf()
    // Checks manually if a character already exists in the result
    public static String removeDuplicatesUsingIndexOf(String str) {
        StringBuilder sb = new StringBuilder();

        for (int i = 0; i < str.length(); i++) {
            char ch = str.charAt(i);

            // Append only if the character is not already present
            if (sb.indexOf(String.valueOf(ch)) == -1) {
                sb.append(ch);
            }
        }

        return sb.toString();
    }

    // 3️⃣ Method 3: Using Java 8 Streams
    // Streams API provides a concise way to remove duplicates and collect result
    public static String removeDuplicatesUsingStream(String str) {
        return str.chars()                     // Convert String to IntStream
                  .distinct()                  // Remove duplicate characters
                  .mapToObj(c -> String.valueOf((char) c)) // Convert int back to char
                  .collect(Collectors.joining()); // Join characters to form string
    }

    // Main method to test all three approaches
    public static void main(String[] args) {
        String input = "programming";

        System.out.println("Original string: " + input);
        System.out.println("Using LinkedHashSet: " + removeDuplicatesUsingSet(input));
        System.out.println("Using StringBuilder + indexOf: " + removeDuplicatesUsingIndexOf(input));
        System.out.println("Using Java 8 Streams: " + removeDuplicatesUsingStream(input));
    }
}
