package letsCode;

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class MaxContigousSubarrayLength {

	public static int findMaxLen(String s) {
	    Map<Integer, Integer> map = new HashMap<>();
	    int sum = 0, maxLen = 0;

	    map.put(0, -1); // base condition

	    for (int i = 0; i < s.length(); i++) {
	        if (s.charAt(i) == 'a') {
	            sum += 1; // +1 for 'a'
	        } else {
	            sum -= 1; // -1 for 'b'
	        }

	        if (map.containsKey(sum)) {
	            int prevIndex = map.get(sum);
	            int length = i - prevIndex;
	            maxLen = Math.max(maxLen, length);
	        } else {
	            map.put(sum, i);
	        }
	    }

	    return maxLen;
	}
	
	public static int findMaxLength(char[] array) {
        int maxLength = 0;

        for (int i = 0; i < array.length; i++) {
            int countA = 0;
            int countB = 0;

            for (int j = i; j < array.length; j++) {
                if (array[j] == 'a') {
                    countA++;
                } else if (array[j] == 'b') {
                    countB++;
                }

                // Update maxLength if counts are equal
                if (countA == countB) {
                    int currentLength = j - i + 1;
                    maxLength = Math.max(maxLength, currentLength);
                }
            }
        }

        return maxLength;
    }
	public static void main(String[] args) {
		
		System.out.println("Enter the array as aabbaa like that\n");
		Scanner sc = new Scanner(System.in);
		String str = sc.next();
		char[] chars = str.toCharArray();
		sc.close();
		System.out.println("The maximum length is: "+MaxContigousSubarrayLength.findMaxLength(chars));
		System.out.println("The maximum length is: "+MaxContigousSubarrayLength.findMaxLen(str));
	}

}
