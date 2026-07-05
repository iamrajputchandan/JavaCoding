package JavaInterview;

import java.util.Scanner;

public class ReverseNumber {
	
	public static int reverseNum(int num) {
		
		int revnum =0;
		while(num>0) {
			int rem = num%10;
			revnum = revnum*10+rem;
			num = num/10;
		}
		return revnum;
		
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("Enter the Number\n");
		Scanner sc = new Scanner(System.in);
		int num = sc.nextInt();
		sc.close();
		System.out.println("reverse of number: "+ReverseNumber.reverseNum(num));

	}

}
