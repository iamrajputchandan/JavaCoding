package InterviewPractice;

import java.util.Arrays;

public class ReverseString {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String str = "chandan";
		char[] revStr = new char[str.length()];
		int j=0;
		for(int i=str.length()-1;i>=0;i--) {
			revStr[j]= str.charAt(i);
			j++;
		}
		System.out.println(revStr);
	}

}
