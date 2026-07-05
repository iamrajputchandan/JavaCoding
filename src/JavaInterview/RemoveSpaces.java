package JavaInterview;

public class RemoveSpaces {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String str ="chan da n";
		for(int i=0;i<str.length(); i++) {
			if(str.charAt(i)==' ') {
				continue;
			}
			System.out.print(str.charAt(i));
		}

	}

}
