package JavaInterview;

import java.util.Scanner;

public class SumArrayElements {
	
	public static int sumNum(String[] str) {
		int len = str.length;
		int sum=0;
		
		for(int i=0;i<len;i++) {
			sum = sum+Integer.parseInt(str[i]);
		}

		return sum;
		
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("Enter the numbers to add\n");
		Scanner sc = new Scanner(System.in);
		String array = sc.next();
		sc.close();
		String [] splittedArray = array.split(",");
		System.out.println("The sum is: "+sumNum(splittedArray));
		
		
	}

}
