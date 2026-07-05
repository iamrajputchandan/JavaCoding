package JavaInterview;

import java.util.Scanner;

public class StringPalindrome {
	
	public static boolean isPalindrome(String str) {
		
		boolean isPalindrome = false;
		int n=str.length();
		char[] revStr = new char[n];
		int j=0;
		for(int i=n-1;i>=0;i--) {
			revStr[j] = str.charAt(i);
			j++;
		}
		String reverseString = new String(revStr);
		if(str.equals(reverseString)) {
			isPalindrome = true;
		}
		return isPalindrome;
		
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("Enter the string\n");
		Scanner sc = new Scanner(System.in);
		String str = sc.next();
		sc.close();
		System.out.println(StringPalindrome.isPalindrome(str));
		

	}

}
