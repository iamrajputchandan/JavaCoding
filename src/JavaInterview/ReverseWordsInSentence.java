package JavaInterview;

public class ReverseWordsInSentence {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String str = "Hello World is mine";
		String[] splittedStr = str.split(" ");
		
		for(int i=0; i<splittedStr.length; i++) {
			char[] revStr = new char[splittedStr[i].length()];
			int k=0;
			for(int j=splittedStr[i].length()-1; j>=0; j--) {
				revStr[k] = splittedStr[i].charAt(j);
				k++;
			}
			System.out.print(revStr);
			System.out.print(" ");
		}

	}

}
