package JavaInterview;

import java.util.Scanner;

public class StringReverse {
	
	public static char[] reverseString(String revString) {
		
		int n = revString.length();
		char[] revStr = new char[n];
		int j=0;
		for(int i=n-1; i>=0; i--) {
			revStr[j] = revString.charAt(i);
			j++;
		}
		return revStr;
		
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("Enter the string\n");
		Scanner sc = new Scanner(System.in);
		String reverse = sc.nextLine();
		sc.close();
		System.out.println(StringReverse.reverseString(reverse));
		

	}

}
