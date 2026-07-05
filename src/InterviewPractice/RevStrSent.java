package InterviewPractice;

public class RevStrSent {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String str ="Hellow world is mine";
		String[] parts = str.split(" ");
		for(int i=0; i<parts.length;i++) {
			char[] rev = new char[parts[i].length()];
			int k=0;
			for(int j=parts[i].length()-1; j>=0; j--) {
				rev[k] = parts[i].charAt(j);
				k++;
			}
			System.out.print(rev);
			System.out.print(" ");
		}

	}

}
