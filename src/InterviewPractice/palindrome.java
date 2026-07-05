package InterviewPractice;

import java.util.Arrays;

public class palindrome {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String str = "naman";
		char revStr[] = new char[str.length()];
		int j=0;
		for(int i=str.length()-1; i>=0;i--) {
			revStr[j]=str.charAt(i);
			j++;
		}
		System.out.println(revStr);
		System.out.println(str);
		if(str.equals(revStr)) {
			System.out.println("palindrome");
		}else {
			System.out.println("not plaindrome");
		}

	}

}
