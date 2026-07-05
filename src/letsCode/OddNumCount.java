package letsCode;

import java.util.Scanner;

public class OddNumCount {
	
	public static int countOdd(String[] str) {
		int len = str.length;
		int count=0;
		
		for(int i=0;i<len;i++) {
			if(Integer.parseInt(str[i])%2!=0) {
				count++;
			}
		}

		return count;
		
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("Enter the numbers\n");
		Scanner sc = new Scanner(System.in);
		String array = sc.next();
		sc.close();
		String [] splittedArray = array.split(",");
		System.out.println("The count is: "+countOdd(splittedArray));
		
		
	}

}
