package JavaInterview;

public class FirstNonRepeatChar {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String str = "chachanndanmp";
		boolean visited[] = new boolean[str.length()];
		for(int i=0; i<str.length(); i++) {
			
			if(visited[i]) {
				continue;
			}
			boolean isUnique = true;
			for(int j=i+1; j<str.length(); j++) {
				if(str.charAt(i)==str.charAt(j)) {
					isUnique = false;
					visited[j] =true;
					break;
				}
			}
			if(isUnique) {
				System.out.println(str.charAt(i));
				break;
			}
		}

	}

}
