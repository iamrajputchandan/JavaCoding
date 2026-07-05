package JavaInterview;

import java.util.Scanner;

public class Factorial {
	
	public static int fact(int num) {
		
		int fact =1;
		for(int i=num;i>=1;i--) {
			fact = fact*i;
		}
		return fact;
		
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("Enter the number\n");
		Scanner sc = new Scanner(System.in);
		int num = sc.nextInt();
		System.out.println("The factorial of "+num+" is "+Factorial.fact(num));

	}

}
