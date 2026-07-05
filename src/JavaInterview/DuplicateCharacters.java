package JavaInterview;

import java.util.Scanner;

public class DuplicateCharacters {
	
	public static void findDuplicates(String str) {
		
		StringBuilder dupStr = new StringBuilder();
		for(int i=0; i<str.length(); i++) {
			for(int j=i+1; j<str.length();j++) {
				if(str.charAt(i)==str.charAt(j)) {
					dupStr.append(str.charAt(i));
				}
			}
		}
		System.out.println("Duplicates are: "+dupStr);
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the String: \n");
		String str = sc.next();
		sc.close();
		DuplicateCharacters.findDuplicates(str);
		

	}

}
