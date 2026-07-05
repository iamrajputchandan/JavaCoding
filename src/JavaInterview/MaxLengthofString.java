package JavaInterview;

import java.util.Scanner;

public class MaxLengthofString {
	
	public static String maxLength(String str) {
		
		String[] strArray = str.split(" ");
		int len = strArray.length;
		int max =0;
		String maxStr ="";
		for(int i=0;i<len;i++) {
			if(strArray[i].length()>max) {
				max = strArray[i].length();
				maxStr = strArray[i];
				
			}
		}
		return maxStr;
		
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("Enter the sentence\n");
		Scanner sc = new Scanner(System.in);
		String str = sc.nextLine();
		sc.close();
		System.out.println("The max length string is: "+MaxLengthofString.maxLength(str));
		

	}

}
