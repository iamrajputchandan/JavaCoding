package InterviewPractice;

import java.util.HashSet;

public class LongestSubstring1 {
    public static void main(String[] args) {
        
        String str = "abcabcbb";
        
        HashSet<Character> set = new HashSet<>();  // Stores characters in current window
        
        int left = 0;          // Left side of window
        int maxLength = 0;     // Best length found
        int start = 0;         // Starting point of best substring
        
        // Move right pointer one by one
        for (int right = 0; right < str.length(); right++) {
            
            char currentChar = str.charAt(right);
            
            // If we see a duplicate, remove characters from left until duplicate is gone
            while (set.contains(currentChar)) {
                set.remove(str.charAt(left));
                left++;                     // Shrink window from left
            }
            
            // Now add the current character safely
            set.add(currentChar);
            
            // Check if current window is the longest
            if (right - left + 1 > maxLength) {
                maxLength = right - left + 1;
                start = left;
            }
        }
        
        String answer = str.substring(start, start + maxLength);
        
        System.out.println("Longest Substring: " + answer);
        System.out.println("Length: " + maxLength);
    }
}


/*
Step-by-Step with Your Example: "abcabcbb"
Let’s go very slowly:

Start: left = 0, set = empty
right = 0 → 'a' → add → window = "a" → length 1
right = 1 → 'b' → add → window = "ab" → length 2
right = 2 → 'c' → add → window = "abc" → length 3 ← best so far
right = 3 → 'a' → already have 'a' → remove 'a' from left, left becomes 1
Now window = "bc" → add 'a' → window = "bca" → length 3
right = 4 → 'b' → duplicate 'b' → remove from left until 'b' is gone → left moves to 4
window = "ca" → wait, actually it becomes "ab" after cleaning → length 3
And so on...

At the end, the longest is still "abc" of length 3. */