package JavaInterview;

import java.util.Scanner;

public class FibonacciSeries {
	
	public static void fibonacci(int num) {
		int first =0;
		int second =1;
		for(int i=1; i<=num; i++) {
			System.out.print(first + " ");
            int next = first + second;
            first = second;
            second = next;
		}
		
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("Enter the num upto which you want fibonacci series\n");
		Scanner sc = new Scanner(System.in);
		int num = sc.nextInt();
		sc.close();
		FibonacciSeries.fibonacci(num);

	}

}
