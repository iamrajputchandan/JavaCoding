package JavaInterview;

public class RemoveDuplicateLetters {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String str = "chandan";
		boolean isdup[] = new boolean[str.length()];
		for(int i=0; i<str.length();i++) {
			if(isdup[i]) {
				continue;
			}
			for(int j=i+1; j<str.length();j++) {
				if(str.charAt(i)==str.charAt(j)) {
					isdup[j]=true;
				}
			}
		}
		for(int i=0; i<str.length();i++) {
			if(!isdup[i]) {
				System.out.print(str.charAt(i));
			}
		}

	}

}
