package JavaInterview;

import java.util.Arrays;
import java.util.Scanner;

public class StringAnagram {
	
	public static boolean isAnagram(String s1, String s2) {
		
		boolean isAnagram = false;
		
		s1 = s1.toLowerCase();
        s2 = s2.toLowerCase();
        
        char[] arr1 = s1.toCharArray();
        char[] arr2 = s2.toCharArray();
        
     // Sort both arrays
        Arrays.sort(arr1);
        Arrays.sort(arr2);
        
        if (Arrays.equals(arr1, arr2)) {
        	isAnagram = true;
        } else {
        	isAnagram = false;
        }

		return isAnagram;
		
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the first string\n");
		String str1 = sc.next();
		System.out.println("Enter the second string\n");
		String str2 = sc.next();
		System.out.println(StringAnagram.isAnagram(str1, str2));
		
	}

}
