package JavaInterview;

import java.util.Scanner;

public class CountSmallCapitalLetters {
	
	public static void letterCount(String str) {
		
		int upperCaseCount =0;
		int lowerCaseCount =0;
		
		for(int i=0; i<str.length();i++) {
			char ch = str.charAt(i);
			if(Character.isUpperCase(ch)) {
				upperCaseCount++;
			} else if(Character.isLowerCase(ch)) {
				lowerCaseCount++;
			}
		}
		System.out.println("lowerCaseCount: "+lowerCaseCount+"\nupperCaseCount: "+upperCaseCount);
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("Enter the string\n");
		Scanner sc = new Scanner(System.in);
		String str = sc.nextLine();
		sc.close();
		CountSmallCapitalLetters.letterCount(str);
	}

}
