package InterviewPractice;

public class RemoveDuplicateString {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String str = "I love my my india love";
		String[] split = str.split(" ");
		boolean isDuplicate[] = new boolean[split.length];
		for(int i=0; i<split.length; i++) {
			if(isDuplicate[i]) {
				continue;
			}
			for(int j=i+1; j<split.length; j++) {
				if(split[i].equals(split[j])) {
					isDuplicate[j] = true;
				}
			}
		}
		StringBuilder strb = new StringBuilder();
		for(int i=0; i<split.length; i++) {
			if(!isDuplicate[i]) {
				strb.append(split[i]+" ");
			}
		}
		System.out.println(strb);

	}

}
