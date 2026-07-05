package JavaInterview;

import java.util.HashMap;
import java.util.Map;

public class CharacterOccurenceCount {
	
	 // Method 1: Using HashMap
    public static void countWithHashMap(String str) {
        str = str.toLowerCase();
        Map<Character, Integer> charCountMap = new HashMap<>();

        for (char ch : str.toCharArray()) {
            if (ch == ' ') continue; // ignore spaces if needed
            if (charCountMap.containsKey(ch)) {
                charCountMap.put(ch, charCountMap.get(ch) + 1);
            } else {
                charCountMap.put(ch, 1);
            }
        }

        System.out.println("Using HashMap:");
        for (Map.Entry<Character, Integer> entry : charCountMap.entrySet()) {
            System.out.println(entry.getKey() + " : " + entry.getValue());
        }
        System.out.println();
    }

    // Method 2: Without using HashMap (using loops)
    public static void countWithoutHashMap(String str) {
        str = str.toLowerCase();
        char[] chars = str.toCharArray();

        System.out.println("Without HashMap:");
        for (int i = 0; i < chars.length; i++) {
            if (chars[i] == '0' || chars[i] == ' ') continue; // skip counted or space
            int count = 1;

            for (int j = i + 1; j < chars.length; j++) {
                if (chars[i] == chars[j]) {
                    count++;
                    chars[j] = '0'; // mark counted character
                }
            }

            System.out.println(chars[i] + " : " + count);
        }
        System.out.println();
    }

    // Main method
    public static void main(String[] args) {
        String input = "Banana";

        countWithHashMap(input);
        countWithoutHashMap(input);
    }

}
